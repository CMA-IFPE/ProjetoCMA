import { Component } from '@angular/core';
import { DidaticaResponse } from '../interfaces/didatica-response.interface';
import { DidacticsService } from '../../services/didactics.service';
import { ActivatedRoute, Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-consultar-didatica',
  templateUrl: './consultar-didatica.component.html',
  styleUrls: ['./consultar-didatica.component.css']
})
export class ConsultarDidaticaComponent {

  constructor(
    private navegador: Router,
    private route: ActivatedRoute,
    private didaticaService: DidacticsService) {

    this.route.paramMap.subscribe(params => {
      const turma = params.get('codigo');
      const coreo = params.get('didaticaid');
      if (turma) {
        this.idturma = Number(turma);
      }
      if (coreo) {
        this.idcoreo = Number(coreo);
      }

    });

    this.buscar()
  }

  idturma:number;
  idcoreo:number;
      dados: DidaticaResponse;

      buscar(){
        this.didaticaService.buscar(this.idcoreo, this.idturma).subscribe({
          next: (data:DidaticaResponse) =>{
              console.log("retorno da consulta: "+data);
              this.dados = data;
          },
          error: (error:HttpErrorResponse) =>{
            alert(error.error.message);
          }
        })
      }

      voltar(){
        this.navegador.navigate(['client/turma/'+this.idturma+'/coreografias/didaticas']);
      }
}
 