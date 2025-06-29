import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { TurmaDetalheService } from '../services/turma-detalhe.service';
import { AuthService } from 'src/app/features/auth/services/auth.service';

@Component({
  selector: 'app-turma-detalhe',
  templateUrl: './turma-detalhe.component.html',
  styleUrls: ['./turma-detalhe.component.css']
})
export class TurmaDetalheComponent implements OnInit {
  turmaId!: number;
  role: 'aluno' | 'professor' | null = null;
  turma = { nome: '', professor: '' }; // Preencher com base no backend, se quiser
  abaAtiva: 'mural' | 'alunos' | 'atividades' = 'mural';

  constructor(
    private route: ActivatedRoute,
    private authService: AuthService,
    private turmaService: TurmaDetalheService,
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

     // Pegando os dados passados via router state
     const navigation = history.state;
     if (navigation.nome && navigation.professor) {
       this.turma.nome = navigation.nome;
       this.turma.professor = navigation.professor;
     } else {
       // Fallback: fazer requisição se não tiver os dados
       // this.carregarTurma();
     }
   });
  }

  get isAluno(): boolean {
    return this.role === 'aluno';
  }

  get isProfessor(): boolean {
    return this.role === 'professor';
  }

  sairDaTurma() {
    alert("Saiu da turma");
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
