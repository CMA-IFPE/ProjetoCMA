import { Component } from '@angular/core';
import { AuthService } from '../../auth/services/auth.service';
import { LobbyService } from '../services/lobby.service';

import * as bootstrap from 'bootstrap';
import { TurmaResponse } from '../interfaces/turma-response.interface';

import { NgForm } from '@angular/forms';

@Component({
  selector: 'app-lobby',
  templateUrl: './lobby.component.html',
  styleUrls: ['./lobby.component.css'],
})
export class LobbyComponent {
  role: 'aluno' | 'professor' | null = null;
  codigoTurma: string = '';
  mensagemTurma: string = '';
  novaTurmaNome = '';
  paginaAtual = 0;
  totalPaginas = 1;
  mensagemErroCriarTurma = '';

  turmas: TurmaResponse[] = [];

  constructor(
    private authService: AuthService,
    private lobbyService: LobbyService
  ) {}

  ngOnInit(): void {
    const roles = this.authService.getRoles();

    if (roles.includes('professor')) {
      this.role = 'professor';
      this.carregarTurmasProfessor(); // busca real
    } else if (roles.includes('aluno')) {
      this.role = 'aluno';
      // Em breve: carregarTurmasAluno()
    }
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
      next: (novaTurma) => {
        this.turmas.push(novaTurma);

        this.novaTurmaNome = '';
        this.mensagemErroCriarTurma = '';
        bootstrap.Modal.getInstance(
          document.getElementById('modalCriarTurma')!
        )?.hide();
        form.resetForm();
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

  entrarNaTurma() {
    if (!this.codigoTurma.trim()) {
      this.mensagemTurma = 'Por favor, digite um código válido.';
      return;
    }

    // Aqui vai a lógica de chamada à API
    // Por enquanto, simulando:
    const turmaEncontrada = {
      codigo: 333,
      nome: 'professor',
      professor: 'Professor Simulado',
    };

    // Adiciona à lista de turmas (você pode trocar pela resposta da API depois)
    this.turmas.push(turmaEncontrada);
    this.mensagemTurma = `Você entrou na turma: ${turmaEncontrada.nome}`;
    this.codigoTurma = '';
  }

  copiarCodigo(turmaId: number) {
    navigator.clipboard.writeText(turmaId.toString()).then(() => {
      alert('Código da turma copiado!');
    });
  }

  copiarLinkConvite(turmaId: number) {
    const baseUrl = window.location.origin;
    const link = `${baseUrl}/entrar-turma/${turmaId}`;
    navigator.clipboard.writeText(link).then(() => {
      alert('Link de convite copiado!');
    });
  }

  abrirModalAdicionarAluno(turmaId: number) {
    console.log('Abrindo modal para adicionar aluno à turma:', turmaId);
    // Lógica futura para abrir modal ou componente
  }
}
