import { Component } from '@angular/core';
import { AuthService } from '../../auth/services/auth.service';

@Component({
  selector: 'app-lobby',
  templateUrl: './lobby.component.html',
  styleUrls: ['./lobby.component.css'],
})
export class LobbyComponent {
  role: 'aluno' | 'professor' | null = null;

  turmas = [
    {
      nome: 'Turma 1',
      professor: 'Flávio da Silva',
      color: '#1a73e8',
    },
    {
      nome: 'Turma 2',
      professor: 'Mércio Oliveira',
      color: '#3f51b5',
    },
  ];

  constructor(private authService: AuthService) {}

  ngOnInit(): void {
    const roles = this.authService.getRoles();

    if (roles.includes('professor')) {
      this.role = 'professor';
    } else if (roles.includes('aluno')) {
      this.role = 'aluno';
    }
  }

  get isAluno(): boolean {
    return this.role === 'aluno';
  }

  get isProfessor(): boolean {
    return this.role === 'professor';
  }
}
