import { Component, Input, OnInit } from '@angular/core';
import { Comentario } from '../interfaces/comentario.interface';
import { TurmaDetalheService } from '../services/turma-detalhe.service';

@Component({
  selector: 'app-comentario-postagem',
  templateUrl: './comentario-postagem.component.html',
  styleUrls: ['./comentario-postagem.component.css'],
})
export class ComentarioPostagemComponent implements OnInit {
  @Input() postagemId!: number;

  comentarios: Comentario[] = [];
  comentariosVisiveis: Comentario[] = [];
  mostrarTodos = false;
  comentarioFocado: boolean = false;

  novoComentario = '';

  constructor(private turmaService: TurmaDetalheService) {}

  ngOnInit() {
    this.carregarComentarios();
  }

  carregarComentarios() {
    this.turmaService.getComentarios(this.postagemId).subscribe({
      next: (res) => {
        this.comentarios = res;
        this.atualizarComentariosVisiveis();
      },
      error: (err) => {
        console.error('Erro ao carregar comentários:', err);
      },
    });
  }

  atualizarComentariosVisiveis() {
    this.comentariosVisiveis = this.mostrarTodos
      ? this.comentarios
      : this.comentarios.slice(0, 1);
  }

  mostrarMais() {
    this.mostrarTodos = true;
    this.atualizarComentariosVisiveis();
  }

  comentar() {
    const mensagem = this.novoComentario.trim();
    if (!mensagem) return;

    this.turmaService.comentarPostagem(this.postagemId, mensagem).subscribe({
      next: () => {
        const novo: Comentario = { id: 0, mensagem, nomeAutor: 'Você' };
        this.comentarios.push(novo);
        this.novoComentario = '';
        this.atualizarComentariosVisiveis();
      },
      error: (err) => {
        console.error('Erro ao comentar:', err);
      },
    });
  }
}
