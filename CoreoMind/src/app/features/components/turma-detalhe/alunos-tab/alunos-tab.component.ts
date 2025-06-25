import { Component, Input, OnInit } from '@angular/core';
import { Aluno } from '../interfaces/aluno.interface';
import { TurmaDetalheService } from '../services/turma-detalhe.service';

@Component({
  selector: 'app-alunos-tab',
  templateUrl: './alunos-tab.component.html',
  styleUrls: ['./alunos-tab.component.css']
})
export class AlunosTabComponent implements OnInit {
 @Input() turmaId!: number;

  alunos: Aluno[] = [];
  paginaAtual = 0;
  totalPaginas = 1;

  constructor(private turmaService: TurmaDetalheService) {}

  ngOnInit(): void {
    this.carregarAlunos();
  }

  carregarAlunos(pagina: number = 0): void {
    this.turmaService.getAlunosDaTurma(this.turmaId, pagina).subscribe({
      next: (res) => {
        this.alunos = res.content;
        this.paginaAtual = res.number;
        this.totalPaginas = res.totalPages;
      },
      error: (err) => {
        console.error('Erro ao carregar alunos:', err);
      }
    });
  }

  mudarPagina(offset: number): void {
    const novaPagina = this.paginaAtual + offset;
    if (novaPagina >= 0 && novaPagina < this.totalPaginas) {
      this.carregarAlunos(novaPagina);
    }
  }
}
