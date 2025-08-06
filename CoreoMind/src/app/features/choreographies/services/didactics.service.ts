import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'src/environments/environment.dev';
import {   DidaticaResponse,AspectoDTO,MaterialDTO,MetodoDTO,MomentoDTO,PlataformaDigitalDTO,RecursoIndividualDTO  } from '../components/interfaces/didatica-response.interface';
import { Observable } from 'rxjs';
import { PaginacaoDidaticaResponse } from '../components/interfaces/paginacao-didatica-response.interface';

@Injectable({
  providedIn: 'root'
})
export class DidacticsService {
  public urlBase = environment.urlBase;

  constructor(private http: HttpClient) {}

  criarDidatica(nome: string): Observable<DidaticaResponse> {
    return this.http.post<DidaticaResponse>(`${this.urlBase}/turma/{turmaid}/didatica/criar`, {
      
      nome,
    });
  }

  getDidatica(turmaId: number,pagina = 0): Observable<PaginacaoDidaticaResponse> {
    return this.http.get<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/listar?pagina=${pagina}`
    );
  }

  addmaterial(turmaId: number,didaticaId: number,pagina = 0, material: MaterialDTO[] ): Observable<PaginacaoDidaticaResponse> {
    return this.http.put<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/anexar/${didaticaId}/materiais?pagina=${pagina}`,{
       body: material
      }
    );
  }

  addMomentos(turmaId: number,didaticaId: number,pagina = 0, momentos: MomentoDTO[]): Observable<PaginacaoDidaticaResponse> {
    return this.http.put<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/anexar/${didaticaId}/momento?pagina=${pagina}`,{
        body: momentos,
      }
    )
  }

  addAspecto(turmaId: number,didaticaId: number,pagina = 0, aspectos: AspectoDTO[]): Observable<PaginacaoDidaticaResponse> {
    return this.http.put<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/anexar/${didaticaId}/Aspectos?pagina=${pagina}`,{
        body: aspectos
      }
    );
  }

   addPlataforma(turmaId: number,didaticaId: number,pagina = 0, plataformas: PlataformaDigitalDTO[]): Observable<PaginacaoDidaticaResponse> {
    return this.http.put<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/anexar/${didaticaId}/plataforma?pagina=${pagina}`,{
        body: plataformas
      }
    );
  }

   addRecursos(turmaId: number,didaticaId: number,pagina = 0, recursos: RecursoIndividualDTO[]): Observable<PaginacaoDidaticaResponse> {
    return this.http.put<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/anexar/${didaticaId}/Recursos/individua?pagina=${pagina}`,{
        body: recursos
      }
    );
  }
 
  excluirDIdatica(turmaId: number,didaticaId: number, senha: string) {
    return this.http.delete(
      `${this.urlBase}/turma/${turmaId}/didatica/deletar/${didaticaId}`
    );
  }
}

