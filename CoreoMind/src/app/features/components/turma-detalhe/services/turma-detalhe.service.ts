import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';

import { environment } from 'src/environments/environment.dev';
import { Observable } from 'rxjs';
import { PostagemPage } from '../interfaces/postagem-page.interface';
import { AlunoPage } from '../interfaces/aluno-page.interface';
import { Comentario } from '../interfaces/comentario.interface';

@Injectable({
  providedIn: 'root',
})
export class TurmaDetalheService {
  public urlBase = environment.urlBase;

  constructor(private http: HttpClient) {}

  getComentarios(postagemId: number): Observable<Comentario[]> {
    return this.http.get<Comentario[]>(
      `${this.urlBase}/api/v1/comentar/postagem/${postagemId}`
    );
  }

  comentarPostagem(postagemId: number, mensagem: string) {
    const url = `${this.urlBase}/api/v1/comentar/postagem/${postagemId}`;
    return this.http.post<Comentario[]>(url, mensagem, {
      responseType: 'json',
    });
  }

  // Busca postagens de uma turma com paginação
  getPostagens(turmaId: number, pagina = 0): Observable<PostagemPage> {
    return this.http.get<PostagemPage>(
      `${this.urlBase}/api/v1/postar/turma/${turmaId}?pagina=${pagina}&linhas=6&ordarPor=datapublicacao&ordem=DESC`
    );
  }

  // Publica uma nova postagem na turma
  publicarPostagem(
    turmaId: number,
    data: { titulo: string; conteudo: string }
  ): Observable<any> {
    return this.http.post(
      `${this.urlBase}/api/v1/postar/turma/${turmaId}`,
      data
    );
  }

  // Lista os alunos da turma com paginação
  getAlunosDaTurma(turmaId: number, pagina = 0, linhas = 10) {
    return this.http.get<AlunoPage>(
      `${this.urlBase}/api/v1/turma/${turmaId}/alunos?pagina=${pagina}&linhas=${linhas}&ordarPor=nome&ordem=ASC`
    );
  }

  // Expulsa um aluno da turma
  expulsarAluno(turmaId: number, alunoId: number) {
    return this.http.post(
      `${this.urlBase}/api/v1/turma/${turmaId}/expulsar/${alunoId}`,
      {}
    );
  }

  //Permite ao aluno sair da turma
  sairDaTurma(turmaId: number, senha: string) {
    return this.http.request(
      'DELETE',
      `${this.urlBase}/api/v1/turma/${turmaId}/sair`,
      {
        body: senha,
      }
    );
  }

  // Busca as coreografias associadas a um aluno específico
  getCoreografiasPorAluno(alunoId: number): Observable<any[]> {
    return this.http.get<any[]>(
      `${this.urlBase}/api/v1/coreografias/aluno/${alunoId}`
    );
  }

  // Busca as atividades relacionadas a uma coreografia específica
  getAtividadesPorCoreografia(coreografiaId: number): Observable<any[]> {
    return this.http.get<any[]>(
      `${this.urlBase}/api/v1/atividades/coreografia/${coreografiaId}`
    );
  }
}
