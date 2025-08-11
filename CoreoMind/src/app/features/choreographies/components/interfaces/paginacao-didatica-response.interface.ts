import { DidaticaResponse } from './didatica-response.interface';

export interface PaginacaoDidaticaResponse {
  content: DidaticaResponse[];
  number: number;         // Página atual
  totalPages: number;     // Total de páginas
  totalElements: number;  // Total de turmas
  size: number;           // Tamanho da página
  first: boolean;
  last: boolean;
}
