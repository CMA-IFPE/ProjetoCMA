import { Component, Input } from '@angular/core';
import { Comentario } from '../interfaces/comentario.interface';
import { TurmaDetalheService } from '../services/turma-detalhe.service';


@Component({
  selector: 'app-comentario-postagem',
  templateUrl: './comentario-postagem.component.html',
  styleUrls: ['./comentario-postagem.component.css']
})
export class ComentarioPostagemComponent {
  @Input() postagemId!: number;
  @Input() comentarios: Comentario[] = [];

  novoComentario = '';

  constructor(private turmaService: TurmaDetalheService) {}

  comentar() {
    const texto = this.novoComentario.trim();
    if (!texto) return;

    this.turmaService.comentarPostagem(this.postagemId, texto).subscribe({
      next: () => {
        // Adiciona novo comentário localmente (evita recarregar tudo)
        this.comentarios.push({ id: 0, texto, autor: 'Você' }); // id fictício e autor temporário
        this.novoComentario = '';
      },
      error: (err) => {
        console.error('Erro ao comentar:', err);
      }
    });
  }
}
