import { Component ,  ElementRef, OnInit, ViewChild } from '@angular/core';

import { AuthService } from '../../../auth/services/auth.service';
import { DidacticsService } from '../../services/didactics.service';

import * as bootstrap from 'bootstrap';
import {  DidaticaResponse } from '../interfaces/didatica-response.interface';

import { NgForm } from '@angular/forms';
import { Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import { PaginacaoDidaticaResponse } from '../interfaces/paginacao-didatica-response.interface';


@Component({
  selector: 'app-didactics',
  templateUrl: './didactics.component.html',
  styleUrls: ['./didactics.component.css']
})
export class DidacticsComponent implements OnInit{
  constructor(
    private didaticaService: DidacticsService

  ){
    
  }
  idturma: number =1;
  didaticas: DidaticaResponse[]= []
  ultimaPagina:number =0;
  paginaAtual:number =0;

  ngOnInit(): void {
    this.coletar()
  }
  navegar(idcoreo: number){
    console.log("pagina atual "+ this.paginaAtual)
        console.log("pagina ultima "+ this.ultimaPagina)
        console.log("didadita" + this.didaticas)

  }

  coletar(pagina:number = 0){
    console.log("executado")
    this.didaticaService.getDidatica(this.idturma, pagina).subscribe({
      next: (data: PaginacaoDidaticaResponse) =>{
        console.log(data)
            console.log("sucesso")

        this.didaticas = data.content;
        this.ultimaPagina = data.totalPages
        this.paginaAtual= data.number

         console.log("pagina atual "+ this.paginaAtual)
        console.log("pagina ultima "+ this.ultimaPagina)
        console.log("didadita" + this.didaticas)

      },
      error: (erro:HttpErrorResponse) =>{
        console.log(erro.status)
                console.log(erro.message)

                    console.log("erro")

      }
    })
  }
}