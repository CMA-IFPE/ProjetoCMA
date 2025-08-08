import { AspectoDTO, MaterialDTO, MomentoDTO, PlataformaDigitalDTO, RecursoIndividualDTO } from "./didatica-response.interface";

export interface DidaticaRequest {
  metaaprendizagem: string;
  metodologiaativa: string;
  nomeDisciplina: string;
  conteudo: string;
  quantidadeaulas: number;
  duracaoaula: number;
  modalidadeaula: 'Presencial' | 'Remoto' | 'Híbrido';
  opsfpip: string;
  acesso: boolean;

  materiaisdto: MaterialDTO[];
  prataformasdigitaisdto: PlataformaDigitalDTO[];
  recursosIndividuadto: RecursoIndividualDTO[];
  aspectosdto: AspectoDTO[];
  momentosdto: MomentoDTO[];
}
