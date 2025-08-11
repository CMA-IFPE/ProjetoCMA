import { Comentario } from "./comentario.interface";

export interface Postagem {
  id: number;
  titulo: string;
  conteudo: string;
  autor: string;
  data: string;
  hora: string;
  comentarios: Comentario[];
}
