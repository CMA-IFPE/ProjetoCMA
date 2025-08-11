import { Component, ElementRef, ViewChild } from '@angular/core';
import { AuthService } from '../../auth/services/auth.service';
import { LobbyService } from '../services/lobby.service';

import * as bootstrap from 'bootstrap';
import { TurmaResponse } from '../interfaces/turma-response.interface';

import { NgForm } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-lobby',
  templateUrl: './lobby.component.html',
  styleUrls: ['./lobby.component.css'],
})
export class LobbyComponent {
  role: 'aluno' | 'professor' | null = null;
  codigoTurma: string = '';
  nomeTurma: string = '';
  mensagemTurma: string = '';
  novaTurmaNome = '';
  paginaAtual = 0;
  totalPaginas = 1;
  mensagemErroCriarTurma = '';
  questVarkRespondido = false;
  questHonneyRespondido = false;
  carregando = false;

  turmas: TurmaResponse[] = [];

  turmaAbertaId: number | null = null;
  dropdownTop: number = 0;
  dropdownLeft: number = 0;

  mostrarConfirmacaoExclusao = false;
  senhaConfirmacao = '';
  processandoExclusao = false;
  erroExclusao = '';
  turmaIdParaExcluir: number | null = null;

  @ViewChild('dropdownRef', { read: ElementRef }) dropdownRef!: ElementRef;

  alternarMenu(turmaId: number, event?: MouseEvent) {
    if (this.turmaAbertaId === turmaId) {
      this.turmaAbertaId = null;
      return;
    }

    this.turmaAbertaId = turmaId;

    if (event) {
      const rect = (event.target as HTMLElement).getBoundingClientRect();
      this.dropdownTop = rect.bottom + 5;
      this.dropdownLeft = rect.right - 150;
    }
  }

  constructor(
    private authService: AuthService,
    private lobbyService: LobbyService,
    private router: Router
  ) {}

  ngOnInit(): void {
    const roles = this.authService.getRoles();

    this.carregando = true;

    if (roles.includes('professor')) {
      this.role = 'professor';
      this.carregarTurmasProfessor(); // busca real
    } else if (roles.includes('aluno')) {
      this.role = 'aluno';
      this.carregarTurmasAluno();
      this.carregarStatusQuestionarios();
    }
  }

  carregarStatusQuestionarios() {
    this.lobbyService.getQuestionarios().subscribe({
      next: (res) => {
        this.questVarkRespondido = res.questVack.respondido;
        this.questHonneyRespondido = res.questHonney.respondido;
      },
      error: (err) => {
        console.error('Erro ao buscar status dos questionários:', err);
      },
    });
  }

  irParaDetalhes(turma: TurmaResponse) {
    sessionStorage.setItem('nomeTurma', turma.nome);
    sessionStorage.setItem('professorTurma', turma.professor);

    this.router.navigate(['/client/turma', turma.codigo], {
      state: { nome: turma.nome, professor: turma.professor },
    });
  }

  carregarTurmasProfessor(pagina: number = 0) {
    this.lobbyService.getTurmasProfessor(pagina).subscribe({
      next: (res) => {
        this.turmas = res.content;
        this.paginaAtual = res.number;
        this.totalPaginas = res.totalPages;
      },
      error: (err) => {
        console.error('Erro ao buscar turmas do professor:', err);
      },
      complete: () => {
        this.carregando = false;
      },
    });
  }

  carregarTurmasAluno(pagina: number = 0) {
    this.lobbyService.getTurmasAluno(pagina).subscribe({
      next: (res) => {
        this.turmas = res.content;
        this.paginaAtual = res.number;
        this.totalPaginas = res.totalPages;
      },
      error: (err) => {
        console.error('Erro ao buscar turmas do aluno:', err);
      },
      complete: () => {
        this.carregando = false;
      },
    });
  }

  get isAluno(): boolean {
    return this.role === 'aluno';
  }

  get isProfessor(): boolean {
    return this.role === 'professor';
  }

  abrirModalCriarTurma() {
    const modal = new bootstrap.Modal(
      document.getElementById('modalCriarTurma')!
    );
    modal.show();
  }

  criarNovaTurma(form: NgForm) {
    if (form.invalid) {
      return;
    }

    this.lobbyService.criarTurma(this.novaTurmaNome).subscribe({
      next: () => {
        this.novaTurmaNome = '';
        this.mensagemErroCriarTurma = '';

        // Fecha o modal
        bootstrap.Modal.getInstance(
          document.getElementById('modalCriarTurma')!
        )?.hide();

        // Reseta o formulário
        form.resetForm();

        // Recarrega as turmas (atualiza a lista)
        this.carregarTurmasProfessor();
      },
      error: (err) => {
        if (err.status === 422 && err.error?.message) {
          this.mensagemErroCriarTurma = err.error.message;
        } else {
          this.mensagemErroCriarTurma = 'Erro ao criar turma. Tente novamente.';
        }
      },
    });
  }

  entrarNaTurmaComModal() {
    this.mensagemTurma = ''; // Limpa mensagens anteriores

    if (this.codigoTurma) {
      this.lobbyService.entrarNaTurmaPorId(Number(this.codigoTurma)).subscribe({
        next: () => {
          this.mensagemTurma = 'Você entrou na turma com sucesso!';
          this.carregarTurmasAluno();
          this.fecharModal('modalParticiparTurma');
        },
        error: (err) => {
          if (err.status === 404) {
            this.mensagemTurma = 'Turma não encontrada.';
          } else if (err.status === 422) {
            this.mensagemTurma =
              'Um Aluno não pode entrar em uma turma em que ele já é aluno.';
          } else {
            this.mensagemTurma = 'Erro ao entrar na turma.';
          }
          console.error(err);
        },
      });
    } else if (this.nomeTurma) {
      this.lobbyService.entrarNaTurmaPorNome(this.nomeTurma).subscribe({
        next: () => {
          this.mensagemTurma = 'Você entrou na turma com sucesso!';
          this.carregarTurmasAluno();
          this.fecharModal('modalParticiparTurma');
        },
        error: (err) => {
          if (err.status === 404) {
            this.mensagemTurma = 'Turma não encontrada.';
          } else if (err.status === 422) {
            this.mensagemTurma =
              'Um Aluno não pode entrar em uma turma em que ele já é aluno.';
          } else {
            this.mensagemTurma = 'Erro ao entrar na turma.';
          }
          console.error(err);
        },
      });
    }
  }

  abrirModalParticiparTurma() {
    this.mensagemTurma = '';
    this.codigoTurma = '';
    this.nomeTurma = '';
    const modal = new bootstrap.Modal(
      document.getElementById('modalParticiparTurma')!
    );
    modal.show();
  }

  fecharModal(id: string) {
    const modalEl = document.getElementById(id);
    if (modalEl) bootstrap.Modal.getInstance(modalEl)?.hide();
  }

  copiarCodigo(turmaId: number) {
    navigator.clipboard.writeText(turmaId.toString()).then(() => {
      alert('Código da turma copiado!');
    });
  }

  copiarLinkConvite(turmaId: number) {
    const baseUrl = window.location.origin;
    const link = `${baseUrl}/client/entrar-turma/${turmaId}`;
    navigator.clipboard.writeText(link).then(() => {
      alert('Link de convite copiado!');
    });
  }

  abrirModalAdicionarAluno(turmaId: number) {
    console.log('Abrindo modal para adicionar aluno à turma:', turmaId);
    // Lógica futura para abrir modal ou componente
  }

  abrirModalExcluirTurma(turmaId: number) {
    this.turmaIdParaExcluir = turmaId;
    this.senhaConfirmacao = '';
    this.erroExclusao = '';
    this.mostrarConfirmacaoExclusao = true;
  }

  fecharModalExcluirTurma() {
    this.mostrarConfirmacaoExclusao = false;
    this.turmaIdParaExcluir = null;
  }

  confirmarExclusaoDaTurma() {
    if (!this.senhaConfirmacao.trim()) {
      this.erroExclusao = 'A senha é obrigatória.';
      return;
    }

    if (!this.turmaIdParaExcluir) {
      this.erroExclusao = 'Erro interno: turma não selecionada.';
      return;
    }

    this.processandoExclusao = true;
    this.erroExclusao = '';

    this.lobbyService
      .excluirTurma(this.turmaIdParaExcluir, this.senhaConfirmacao)
      .subscribe({
        next: () => {
          alert('Turma excluída com sucesso.');
          this.fecharModalExcluirTurma();
          this.carregarTurmasProfessor();
        },
        error: (err) => {
          console.error(err);
          this.erroExclusao = 'Senha incorreta ou erro ao excluir a turma.';
          this.processandoExclusao = false;
        },
      });
  }
}
