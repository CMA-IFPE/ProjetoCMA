import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'src/environments/environment.dev';
import { DidaticaResponse, AspectoDTO, MaterialDTO, MetodoDTO, MomentoDTO, PlataformaDigitalDTO, RecursoIndividualDTO } from '../components/interfaces/didatica-response.interface';
import { Observable } from 'rxjs';
import { PaginacaoDidaticaResponse } from '../components/interfaces/paginacao-didatica-response.interface';
import { DidaticaRequest } from '../components/interfaces/didatica-request.interface';

@Injectable({
  providedIn: 'root'
})
export class DidacticsService {
  public urlBase = environment.urlBase;

  constructor(private http: HttpClient) { }
  criarDidatica(dados: DidaticaRequest, turmaid: number): Observable<DidaticaResponse> {
    console.log(dados)

    return this.http.post<DidaticaResponse>(`${this.urlBase}/turma/${turmaid}/didatica/criar`,
      dados
    );
  }

  getDidatica(turmaId: number, pagina = 0): Observable<PaginacaoDidaticaResponse> {
    return this.http.get<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/listar?pagina=${pagina}`
    );
  }

   buscar(idcoreo:number, turmaId: number): Observable<DidaticaResponse> {
    return this.http.get<DidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/buscar/${idcoreo}`
    );
  }

  addmaterial(turmaId: number, didaticaId: number, pagina = 0, material: MaterialDTO[]): Observable<PaginacaoDidaticaResponse> {
    return this.http.put<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/anexar/${didaticaId}/materiais?pagina=${pagina}`,
      material

    );
  }

  addMomentos(turmaId: number, didaticaId: number, pagina = 0, momentos: MomentoDTO[]): Observable<PaginacaoDidaticaResponse> {
    return this.http.put<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/anexar/${didaticaId}/momento?pagina=${pagina}`,
      momentos
    )
  }

  addAspecto(turmaId: number, didaticaId: number, pagina = 0, aspectos: AspectoDTO[]): Observable<PaginacaoDidaticaResponse> {
    return this.http.put<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/anexar/${didaticaId}/Aspectos?pagina=${pagina}`,
      aspectos

    );
  }

  addPlataforma(turmaId: number, didaticaId: number, pagina = 0, plataformas: PlataformaDigitalDTO[]): Observable<PaginacaoDidaticaResponse> {
    return this.http.put<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/anexar/${didaticaId}/plataforma?pagina=${pagina}`,
      plataformas

    );
  }

  addRecursos(turmaId: number, didaticaId: number, pagina = 0, recursos: RecursoIndividualDTO[]): Observable<PaginacaoDidaticaResponse> {
    return this.http.put<PaginacaoDidaticaResponse>(
      `${this.urlBase}/turma/${turmaId}/didatica/anexar/${didaticaId}/Recursos/individua?pagina=${pagina}`,
      recursos

    );
  }

  excluirDIdatica(turmaId: number, didaticaId: number, senha: string) {
    return this.http.delete(
      `${this.urlBase}/turma/${turmaId}/didatica/deletar/${didaticaId}`
    );
  }
}

