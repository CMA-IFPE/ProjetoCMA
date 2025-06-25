import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { NgForm } from '@angular/forms';
import { delay } from 'rxjs/operators';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css'],
})
export class LoginComponent implements OnInit {
  username: string = '';
  password: string = '';
  loginError: boolean = false;
  isLoading: boolean = false;

  constructor(private service: AuthService, private router: Router) {}

  ngOnInit(): void {
    if (this.service.isAuthenticated()) {
      this.router.navigate(['/client/lobby']);
    }
  }

  onSubmit(form: NgForm) {
    if (form.invalid) {
      form.control.markAllAsTouched(); // <<< Isso força os campos a "tocarem"
      return; // evita requisição se o formulário for inválido
    }

    this.isLoading = true;

    this.service.login(this.username, this.password).subscribe({
      next: () => {
        this.loginError = false;
        this.isLoading = false;
        this.router.navigate(['/client/lobby']);
      },
      error: () => {
        this.isLoading = false;
        this.loginError = true;
      },
    });
  }
}
