import { Component, ElementRef, OnInit, ViewChild } from '@angular/core';

import { AuthService } from '../../../auth/services/auth.service';
import { DidacticsService } from '../../services/didactics.service';

import * as bootstrap from 'bootstrap';
import { DidaticaResponse } from '../interfaces/didatica-response.interface';

import { NgForm } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import { PaginacaoDidaticaResponse } from '../interfaces/paginacao-didatica-response.interface';


@Component({
  selector: 'app-didactics',
  templateUrl: './didactics.component.html',
  styleUrls: ['./didactics.component.css']
})
export class DidacticsComponent {
  constructor(
    private navegador: Router,
    private route: ActivatedRoute,
    private didaticaService: DidacticsService) {

    this.route.paramMap.subscribe(params => {
      const id = params.get('codigo');
      if (id) {
        this.idturma = +id;
      }
    });

    this.coletar()

  }


  professor: string = '["professor"]'
  papel: string | null = sessionStorage.getItem("roles")
  idturma: number;
  didaticas: DidaticaResponse[] = []
  ultimaPagina: number = 0;
  paginaAtual: number = 0;


  navegar(idcoreo: number, didatica: DidaticaResponse) {

    this.navegador.navigate(['client/turma/' + this.idturma + '/coreografias/didaticas/' + idcoreo + '']);
  }

  navegar2(idcoreo: number) {

    this.navegador.navigate(['client/turma/' + this.idturma + '/coreografias/didaticas/' + idcoreo + '']);

    this.navegador.navigate(['client/turma/' + this.idturma + '/coreografias/didaticas/criar']);
  }

  coletar(pagina: number = 0) {

    if (pagina <= this.ultimaPagina || (pagina == 0 && this.ultimaPagina == 0)) {

      this.didaticaService.getDidatica(this.idturma, pagina).subscribe({
        next: (data: PaginacaoDidaticaResponse) => {


          this.didaticas = data.content;
          this.ultimaPagina = data.totalPages - 1
          this.paginaAtual = pagina

        },
        error: (erro: HttpErrorResponse) => {
          console.log(erro.status)
          console.log(erro.error)
          console.log(erro)

        }
      })
    }
  }

  voltar() {
    this.navegador.navigate(['client/turma/' + this.idturma + '']);
  }
}
