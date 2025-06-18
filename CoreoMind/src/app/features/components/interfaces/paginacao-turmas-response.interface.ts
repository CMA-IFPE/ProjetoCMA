import { TurmaResponse } from './turma-response.interface';

export interface PaginacaoTurmasResponse {
  content: TurmaResponse[];
  number: number;         // Página atual
  totalPages: number;     // Total de páginas
  totalElements: number;  // Total de turmas
  size: number;           // Tamanho da página
  first: boolean;
  last: boolean;
}
