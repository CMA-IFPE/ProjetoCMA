import { Component } from '@angular/core';

@Component({
  selector: 'app-lobby',
  templateUrl: './lobby.component.html',
  styleUrls: ['./lobby.component.css'],
})
export class LobbyComponent {
  role: 'estudante' | 'professor' | null = null;

  turmas = [
    {
      nome: 'ADS 2025.1 - Tópicos',
      professor: 'Flávio Rosendo da Silva Oliveira',
      color: '#1a73e8',
    },
    {
      nome: 'TESE - ADS/25.1',
      professor: 'Mércio Antônio Oliveira de Andrade',
      color: '#3f51b5',
    },
  ];

  ngOnInit(): void {
    // Analisar como pegar a resposta que vem do backend
    this.role = 'professor'; // ou 'professor' quando disponível
  }

  get isEstudante(): boolean {
    return this.role === 'estudante';
  }

  get isProfessor(): boolean {
    return this.role === 'professor';
  }
}
