import { Component, Input, OnInit } from '@angular/core';
import { Postagem } from '../interfaces/postagem.interface';
import { TurmaDetalheService } from '../services/turma-detalhe.service';

@Component({
  selector: 'app-mural-postagens',
  templateUrl: './mural-postagens.component.html',
  styleUrls: ['./mural-postagens.component.css'],
})
export class MuralPostagensComponent implements OnInit {
  @Input() turmaId!: number;
  @Input() isAluno!: boolean;
  @Input() isProfessor!: boolean;

  novoComentario: Record<number, string> = {};
  postagens: Postagem[] = [];
  paginaAtual = 0;
  totalPaginas = 1;
  temMaisPostagens = true;

  postagemExpandida = false;

  novaPostagem = {
    titulo: '',
    conteudo: '',
  };

  constructor(private turmaService: TurmaDetalheService) {}

  ngOnInit() {
    this.carregarPostagens();
  }

  publicarPostagem() {
    const { titulo, conteudo } = this.novaPostagem;

    this.turmaService
      .publicarPostagem(this.turmaId, { titulo, conteudo })
      .subscribe({
        next: () => {
          this.novaPostagem = { titulo: '', conteudo: '' };
          this.paginaAtual = 0;
          this.carregarPostagens();
        },
        error: (err) => {
          console.error('Erro ao publicar postagem:', err);
        },
      });
  }

  carregarPostagens(pagina: number = 0) {
    this.turmaService.getPostagens(this.turmaId, pagina).subscribe({
      next: (res) => {
        this.postagens = res.content;
        this.paginaAtual = res.number;
        this.totalPaginas = res.totalPages;
        this.temMaisPostagens = !res.last;
      },
      error: (err) => {
        console.error('Erro ao carregar postagens:', err);
      },
    });
  }

  mudarPagina(offset: number) {
    const novaPagina = this.paginaAtual + offset;
    if (novaPagina >= 0 && novaPagina < this.totalPaginas) {
      this.carregarPostagens(novaPagina);
    }
  }

  comentar(postagemId: number) {
    const texto = this.novoComentario[postagemId];
    if (!texto?.trim()) return;

    this.turmaService.comentarPostagem(postagemId, texto).subscribe({
      next: () => {
        // Atualiza a lista de postagens
        this.carregarPostagens();
        // Limpa o input
        this.novoComentario[postagemId] = '';
      },
      error: (err) => {
        console.error('Erro ao comentar:', err);
      },
    });
  }

  formatarDataEHora(data: string, hora: string): string {
    const meses: { [key: string]: string } = {
      JANUARY: 'janeiro',
      FEBRUARY: 'fevereiro',
      MARCH: 'março',
      APRIL: 'abril',
      MAY: 'maio',
      JUNE: 'junho',
      JULY: 'julho',
      AUGUST: 'agosto',
      SEPTEMBER: 'setembro',
      OCTOBER: 'outubro',
      NOVEMBER: 'novembro',
      DECEMBER: 'dezembro',
    };

    try {
      const [diaStr, mesIngles, anoStr] = data.split('/');
      const dia = diaStr.padStart(2, '0');
      const mesPt = meses[mesIngles.toUpperCase()];
      const horaFormatada = hora.padStart(5, '0'); // Ex: 0:42 => 00:42

      if (!mesPt) throw new Error('Mês inválido');

      return `${dia} de ${mesPt} de ${anoStr} às ${horaFormatada}`;
    } catch (err) {
      return `${data} ${hora}`;
    }
  }

  cancelarPostagem() {
    this.novaPostagem.conteudo = '';
    this.postagemExpandida = false;
  }

  expandirPostagem(event: Event) {
  event.stopPropagation(); // evita conflitos
  this.postagemExpandida = true;
}
}
