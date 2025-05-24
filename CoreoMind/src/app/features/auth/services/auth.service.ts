import { Injectable } from '@angular/core';

import { ILoginResponse } from '../interfaces/ILoginResponse';

import { HttpClient } from '@angular/common/http';
import { environment } from 'src/environments/environment.dev';
import { Observable, tap } from 'rxjs';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private urlBase = environment.urlBase;

  constructor(private http: HttpClient, private router: Router) {}

  login(usuario: string, senha: string): Observable<ILoginResponse> {
    console.log(usuario, senha);

    return this.http
      .post<ILoginResponse>(`${this.urlBase}/api/v1/usuario/login`, {
        usuario,
        senha,
      })
      .pipe(
        tap((response) => {
          // Armazenar o token no sessionStorage
          sessionStorage.setItem('token', response.accessToken);
        })
      );
  }

  logout() {
    sessionStorage.removeItem('token');
    this.router.navigate(['/login']);
  }

  isAuthenticated(): boolean {
    return !!sessionStorage.getItem('token');
  }

  getToken(): string | null {
    return sessionStorage.getItem('token');
  }
}
