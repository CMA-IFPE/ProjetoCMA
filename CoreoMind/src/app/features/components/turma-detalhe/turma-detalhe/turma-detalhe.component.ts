import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { TurmaDetalheService } from '../services/turma-detalhe.service';
import { AuthService } from 'src/app/features/auth/services/auth.service';

@Component({
  selector: 'app-turma-detalhe',
  templateUrl: './turma-detalhe.component.html',
  styleUrls: ['./turma-detalhe.component.css'],
})
export class TurmaDetalheComponent implements OnInit {
  turmaId!: number;
  role: 'aluno' | 'professor' | null = null;
  turma = { nome: '', professor: '' }; // Preencher com base no backend, se quiser
  abaAtiva: 'mural' | 'alunos' | 'atividades' = 'mural';

  mostrarConfirmacaoSaida = false;
  senhaConfirmacao = '';
  processandoSaida = false;
  erroSaida = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private authService: AuthService,
    private turmaService: TurmaDetalheService
  ) {}

  ngOnInit(): void {
    const roles = this.authService.getRoles();

    if (roles.includes('professor')) {
      this.role = 'professor';
    } else if (roles.includes('aluno')) {
      this.role = 'aluno';
    }

    this.route.paramMap.subscribe((params) => {
      this.turmaId = Number(params.get('codigo'));

      const navigation = history.state;

      this.turma.nome =
        navigation.nome || sessionStorage.getItem('nomeTurma') || '';
      this.turma.professor =
        navigation.professor || sessionStorage.getItem('professorTurma') || '';

      sessionStorage.setItem('nomeTurma', this.turma.nome);
      sessionStorage.setItem('professorTurma', this.turma.professor);
    });
  }

  get isAluno(): boolean {
    return this.role === 'aluno';
  }

  get isProfessor(): boolean {
    return this.role === 'professor';
  }

  sairDaTurma() {
    alert('Saiu da turma');
  }

  abrirModalConfirmacao() {
    this.senhaConfirmacao = '';
    this.erroSaida = '';
    this.mostrarConfirmacaoSaida = true;
  }

  fecharModalConfirmacao() {
    this.mostrarConfirmacaoSaida = false;
  }

  confirmarSaidaDaTurma() {
    if (!this.senhaConfirmacao.trim()) {
      this.erroSaida = 'A senha é obrigatória.';
      return;
    }

    this.processandoSaida = true;
    this.erroSaida = '';

    this.turmaService
      .sairDaTurma(this.turmaId, this.senhaConfirmacao)
      .subscribe({
        next: () => {
          alert('Você saiu da turma com sucesso.');
          this.fecharModalConfirmacao();
          this.router.navigate(['/client/lobby']);
        },
        error: (err) => {
          console.error(err);
          this.erroSaida = 'Senha incorreta ou erro ao sair da turma.';
          this.processandoSaida = false;
        },
      });
  }

  // Opcional se quiser exibir nome/professor dinamicamente
  // carregarTurma() {
  //   this.turmaService.getDetalhesTurma(this.turmaId).subscribe({
  //     next: (turma) => {
  //       this.turma = turma;
  //     }
  //   });
  // }
}
