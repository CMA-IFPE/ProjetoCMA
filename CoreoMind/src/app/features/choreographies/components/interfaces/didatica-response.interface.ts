export interface MaterialDTO {
  nome: string;
  descricao: string;
}

export interface PlataformaDigitalDTO {
  nome: string;
  descricao: string;
}

export interface MetodoDTO {
  nome: string;
  descricao: string;
}

export interface MomentoDTO {
  metodos: MetodoDTO[];
  duracao: number;
  acaoCognitiva: string;
  avaliacao: string;
  criterioAvaliacao: string;
}

export interface RecursoIndividualDTO {
  nome: string;
  descricao: string;
}

export interface AspectoDTO {
  nome: string;
  descricao: string;
  positivo: boolean;
}

  export interface DidaticaResponse {
  id: number;
  metaaprendizagem: string;
  metodologiaativa: string;
  conteudo: string;
  quantidadeaulas: number;
  duracaoaula: number;
  modalidadeaula: string;
  opsfpip: string;
  quantidadeAlunos: number;
  Docente: string;
  nomeDisciplina: string;
  materiaisdto: MaterialDTO[];
  prataformasdigitaisdto: PlataformaDigitalDTO[];
  momentosdto: MomentoDTO[];
  recursosIndividuadto: RecursoIndividualDTO[];
  aspectosdto: AspectoDTO[];
  dataCriacao: string;
}
