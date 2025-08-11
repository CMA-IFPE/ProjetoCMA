import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { LobbyService } from '../services/lobby.service';

@Component({
  selector: 'app-entrar-turma',
  templateUrl: './entrar-turma.component.html',
  styleUrls: ['./entrar-turma.component.css'],
})
export class EntrarTurmaComponent implements OnInit {
  mensagem: string = 'Entrando na turma...';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private lobbyService: LobbyService
  ) {}

  ngOnInit(): void {
    const turmaId = Number(this.route.snapshot.paramMap.get('id'));

    if (!turmaId || isNaN(turmaId)) {
      this.mensagem = 'ID da turma inválido.';
      return;
    }

    this.lobbyService.entrarNaTurmaPorId(turmaId).subscribe({
      next: () => {
        this.mensagem = 'Você foi adicionado à turma com sucesso!';
        // Redirecionar, se quiser:
        setTimeout(() => this.router.navigate(['/client/lobby']), 2000);
      },
      error: (err) => {
        this.mensagem = 'Erro ao entrar na turma. Talvez você já participe ou não tenha permissão.';
        console.error(err);
      }
    });
  }
}
