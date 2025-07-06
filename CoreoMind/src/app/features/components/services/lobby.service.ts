import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';

import { environment } from 'src/environments/environment.dev';
import { TurmaResponse } from '../interfaces/turma-response.interface';
import { Observable } from 'rxjs';
import { PaginacaoTurmasResponse } from '../interfaces/paginacao-turmas-response.interface';

@Injectable({
  providedIn: 'root',
})
export class LobbyService {
  public urlBase = environment.urlBase;

  constructor(private http: HttpClient) {}

  criarTurma(nome: string): Observable<TurmaResponse> {
    return this.http.post<TurmaResponse>(`${this.urlBase}/api/v1/turma/criar`, {
      nome,
    });
  }

  getTurmasProfessor(pagina = 0): Observable<PaginacaoTurmasResponse> {
    return this.http.get<PaginacaoTurmasResponse>(
      `${this.urlBase}/api/v1/turma/minhasturmas?pagina=${pagina}&linhas=6&ordenarPor=nome&ordem=ASC`
    );
  }

  getTurmasAluno(pagina = 0): Observable<PaginacaoTurmasResponse> {
    return this.http.get<PaginacaoTurmasResponse>(
      `${this.urlBase}/api/v1/turma/?pagina=${pagina}&linhas=6&ordenarPor=nome&ordem=ASC`
    );
  }

  entrarNaTurmaPorId(id: number): Observable<void> {
    return this.http.post<void>(
      `${this.urlBase}/api/v1/turma/entrar/${id}`,
      {}
    );
  }

  entrarNaTurmaPorNome(nome: string): Observable<void> {
    return this.http.post<void>(`${this.urlBase}/api/v1/turma/entrar`, {
      nome,
    });
  }

  getQuestionarios(): Observable<any> {
    return this.http.get<any>(`${this.urlBase}/api/v1/questionario/`);
  }

  excluirTurma(turmaId: number, senha: string) {
    return this.http.request(
      'DELETE',
      `${this.urlBase}/api/v1/turma/${turmaId}`,
      {
        body: senha,
      }
    );
  }
}
