import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { environment } from 'src/environments/environment.dev';

@Injectable({
  providedIn: 'root'
})
export class QuestionnairesService {
  public urlBase = environment.urlBase;

  constructor(private http: HttpClient) {}

  getQuestionarios(): Observable<any> {
    return this.http.get<any>(`${this.urlBase}/api/v1/questionario/`);
  }
}
