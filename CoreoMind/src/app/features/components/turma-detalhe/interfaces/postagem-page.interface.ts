import { Postagem } from "./postagem.interface";

export interface PostagemPage {
  content: Postagem[];
  totalPages: number;
  number: number;
  last: boolean;
}
