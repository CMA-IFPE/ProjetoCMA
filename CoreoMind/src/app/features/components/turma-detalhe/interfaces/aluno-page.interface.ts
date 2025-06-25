import { Aluno } from './aluno.interface';

export interface AlunoPage {
  content: Aluno[];
  number: number;
  totalPages: number;
  totalElements: number;
  last: boolean;
  first: boolean;
}
