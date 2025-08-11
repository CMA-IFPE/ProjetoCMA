import { Component, Input, OnInit } from '@angular/core';
import { Aluno } from '../interfaces/aluno.interface';
import { TurmaDetalheService } from '../services/turma-detalhe.service';
import * as bootstrap from 'bootstrap';

@Component({
  selector: 'app-alunos-tab',
  templateUrl: './alunos-tab.component.html',
  styleUrls: ['./alunos-tab.component.css'],
})
export class AlunosTabComponent implements OnInit {
  @Input() turmaId!: number;
  @Input() isProfessor!: boolean;

  alunos: Aluno[] = [];
  paginaAtual = 0;
  totalPaginas = 1;
  totalAlunos = 0;

  alunoParaExpulsar: Aluno | null = null;
  modalInstance: bootstrap.Modal | null = null;

  // Novas propriedades para exibir coreografias e atividades
  alunoSelecionado: Aluno | null = null;
  coreografiasAluno: any[] = [];
  atividadesDaCoreografia: any[] = [];
  coreografiaSelecionadaId: number | null = null;

  constructor(private turmaService: TurmaDetalheService) {}

  ngOnInit(): void {
    this.carregarAlunos();
  }

  carregarAlunos(pagina: number = 0): void {
    this.turmaService.getAlunosDaTurma(this.turmaId, pagina).subscribe({
      next: (res) => {
        this.alunos = res.content.map((a: any) => ({
          id: a.AlonoID,
          nome: a.ALunoNome,
          possuiCoreografia: a.temCoreografia,
          temCoreografia: a.temCoreografia ?? false,
        }));
        this.paginaAtual = res.number;
        this.totalPaginas = res.totalPages;
        this.totalAlunos = res.totalElements;
      },
      error: (err) => {
        console.error('Erro ao carregar alunos:', err);
      },
    });
  }

  abrirModalExpulsao(aluno: Aluno): void {
    this.alunoParaExpulsar = aluno;
    const modalEl = document.getElementById('modalConfirmarExpulsao');
    if (modalEl) {
      this.modalInstance = bootstrap.Modal.getOrCreateInstance(modalEl);
      this.modalInstance.show();
    }
  }

  gerarCor(nome: string): string {
    // Gera uma cor pseudo-aleatória com base no nome
    const cores = [
      '#0d6efd',
      '#6610f2',
      '#6f42c1',
      '#d63384',
      '#198754',
      '#fd7e14',
    ];
    let hash = 0;
    for (let i = 0; i < nome.length; i++) {
      hash = nome.charCodeAt(i) + ((hash << 5) - hash);
    }
    const index = Math.abs(hash) % cores.length;
    return cores[index];
  }

  mudarPagina(offset: number): void {
    const novaPagina = this.paginaAtual + offset;
    if (novaPagina >= 0 && novaPagina < this.totalPaginas) {
      this.carregarAlunos(novaPagina);
    }
  }

  confirmarExpulsao(): void {
    if (!this.alunoParaExpulsar) return;

    this.turmaService
      .expulsarAluno(this.turmaId, this.alunoParaExpulsar.id)
      .subscribe({
        next: () => {
          this.modalInstance?.hide();
          this.alunoParaExpulsar = null;
          this.carregarAlunos(this.paginaAtual);
          alert('Aluno expulso com sucesso.');
        },
        error: (err) => {
          this.modalInstance?.hide();
          this.alunoParaExpulsar = null;

          if (err.status === 403) {
            alert('Apenas professores podem expulsar alunos.');
          } else if (err.status === 404) {
            alert('Turma, professor ou aluno não encontrado.');
          } else if (err.status === 422) {
            const msg = err.error?.message || '';
            if (msg.includes('expulsar a si mesmo')) {
              alert('Você não pode se expulsar da turma.');
            } else if (msg.includes('não é o titular')) {
              alert('Apenas o professor responsável pode expulsar alunos.');
            } else if (msg.includes('não faz parte da turma')) {
              alert('Este aluno não faz parte da turma.');
            } else if (msg.includes('já foi expulso')) {
              alert('Este aluno já foi expulso anteriormente.');
            } else {
              alert('Erro ao expulsar aluno: ' + msg);
            }
          } else {
            alert('Erro inesperado ao expulsar aluno.');
          }

          console.error('Erro ao expulsar aluno:', err);
        },
      });
  }
  // NOVA FUNÇÃO: ao clicar no aluno, carregar suas coreografias
  selecionarAluno(aluno: Aluno): void {
    this.alunoSelecionado = aluno;
    this.coreografiaSelecionadaId = null;
    this.atividadesDaCoreografia = [];

    this.turmaService.getCoreografiasPorAluno(aluno.id).subscribe({
      next: (coreos) => {
        this.coreografiasAluno = coreos;
      },
      error: (err) => {
        console.error('Erro ao carregar coreografias do aluno:', err);
      },
    });
  }

  // NOVA FUNÇÃO: ao clicar em uma coreografia, carregar atividades
  selecionarCoreografia(coreoId: number): void {
    this.coreografiaSelecionadaId = coreoId;

    this.turmaService.getAtividadesPorCoreografia(coreoId).subscribe({
      next: (ativs) => {
        this.atividadesDaCoreografia = ativs;
      },
      error: (err) => {
        console.error('Erro ao carregar atividades da coreografia:', err);
      },
    });
  }
}
