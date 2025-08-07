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
export class DidacticsComponent implements OnInit {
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

  }




  idturma: number;
  didaticas: DidaticaResponse[] = []
  ultimaPagina: number = 0;
  paginaAtual: number = 0;

  ngOnInit(): void {
    let a = Number(sessionStorage.getItem("pdidatica"));

    if (isNaN(a)) {
      this.coletar()
    } else this.coletar(a);


  }
  navegar(idcoreo: number) {

    sessionStorage.setItem("pdidatica", this.paginaAtual.toString());

    this.navegador.navigate(['client/turma/' + this.idturma + '/coreografias/didaticas/' + idcoreo + '']);
  }

  navegar2(idcoreo: number) {

    sessionStorage.setItem("pdidatica", this.paginaAtual.toString());

    this.navegador.navigate(['client/turma/' + this.idturma + '/coreografias/didaticas/criar']);
  }

  coletar(pagina: number = 0) {
    console.log("executado")

    if (pagina <= this.ultimaPagina || (pagina == 0 && this.ultimaPagina == 0)) {

      this.didaticaService.getDidatica(this.idturma, pagina).subscribe({
        next: (data: PaginacaoDidaticaResponse) => {
          console.log(data)
          console.log("sucesso")

          this.didaticas = data.content;
          this.ultimaPagina = data.totalPages - 1
          this.paginaAtual = pagina

          console.log("pagina atual " + this.paginaAtual)
          console.log("pagina ultima " + this.ultimaPagina)
          console.log("didadita" + this.didaticas)

        },
        error: (erro: HttpErrorResponse) => {
          console.log(erro.status)
          console.log(erro.error.message)

          console.log("erro")

        }
      })
    }
  }
}