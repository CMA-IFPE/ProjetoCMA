import { Component } from '@angular/core';
import { AspectoDTO, DidaticaResponse, MaterialDTO, MetodoDTO, MomentoDTO, PlataformaDigitalDTO, RecursoIndividualDTO } from '../interfaces/didatica-response.interface';
import { DidaticaRequest } from '../interfaces/didatica-request.interface';
import { DidacticsService } from '../../services/didactics.service';
import { HttpErrorResponse } from '@angular/common/http';
import { ActivatedRoute, Router } from '@angular/router';
import { Location } from '@angular/common';


@Component({
  selector: 'app-criar-didatica',
  templateUrl: './criar-didatica.component.html',
  styleUrls: ['./criar-didatica.component.css']
})
export class CriarDidaticaComponent {
  idturma: number

  constructor(
    private navegador: Router,
    private route: ActivatedRoute,
    private didaticaService: DidacticsService,
    private location: Location) {

    this.route.paramMap.subscribe(params => {
      const id = params.get('codigo');
      if (id) {
        this.idturma = Number(id);
      }
    });
  }



  formData: DidaticaRequest = {
    metaaprendizagem: '',
    metodologiaativa: '',
    nomeDisciplina: '',
    conteudo: '',
    quantidadeaulas: 0,
    duracaoaula: 0,
    modalidadeaula: 'Presencial',
    opsfpip: '',
    acesso: false,
    materiaisdto: [],
    prataformasdigitaisdto: [],
    momentosdto: [],
    recursosIndividuadto: [],
    aspectosdto: []
  };

  // Campos auxiliares para os inputs temporários
  novoMaterial: MaterialDTO = { nome: '', descricao: '' };
  novaPlataforma: PlataformaDigitalDTO = { nome: '', descricao: '' };
  novoRecurso: RecursoIndividualDTO = { nome: '', descricao: '' };
  novoAspecto: AspectoDTO = { nome: '', descricao: '', positivo: true };
  novoMetodo: MetodoDTO = { nome: '', descricao: '' };

  novoMomento: MomentoDTO = {
    duracao: 0,
    acaoCognitiva: '',
    avaliacao: '',
    criterioAvaliacao: '',
    metodos: [],
  };

  onSubmit() {
    console.log(this.formData + "/n nova linha /n")

    this.didaticaService.criarDidatica(this.formData, this.idturma).subscribe({
      next: (dados: DidaticaResponse) => {
        console.log(dados)
        sessionStorage.setItem("didatica", JSON.stringify(dados));

        this.navegador.navigate(['client/turma/' + this.idturma + '/coreografias/didaticas/' + dados.id + '']);

      },
      error: (error: HttpErrorResponse) => {
        console.log(error.error.message)
        console.log(error.status)
        console.log(this.formData);
        alert(error.error.message)


      }
    })

  }

  voltar() {
    this.location.back();
  }

  adicionarMaterial() {
    if (this.novoMaterial.nome && this.novoMaterial.descricao) {
      this.formData.materiaisdto.push({ ...this.novoMaterial });
      this.novoMaterial = { nome: '', descricao: '' };
    }
  }

  adicionarPlataforma() {
    if (this.novaPlataforma.nome && this.novaPlataforma.descricao) {
      this.formData.prataformasdigitaisdto.push({ ...this.novaPlataforma });
      this.novaPlataforma = { nome: '', descricao: '' };
    }
  }

  adicionarRecurso() {
    if (this.novoRecurso.nome && this.novoRecurso.descricao) {
      this.formData.recursosIndividuadto.push({ ...this.novoRecurso });
      this.novoRecurso = { nome: '', descricao: '' };
    }
  }

  adicionarAspecto() {
    if (this.novoAspecto.nome && this.novoAspecto.descricao) {
      this.formData.aspectosdto.push({ ...this.novoAspecto });
      this.novoAspecto = { nome: '', descricao: '', positivo: true };
    }
  }

  adicionarMetodo() {
    if (this.novoMetodo.nome && this.novoMetodo.descricao) {
      this.novoMomento.metodos.push({ ...this.novoMetodo });
      this.novoMetodo = { nome: '', descricao: '' };
    }
  }

  adicionarMomento() {
    if (
      this.novoMomento.duracao &&
      this.novoMomento.acaoCognitiva &&
      this.novoMomento.avaliacao &&
      this.novoMomento.criterioAvaliacao &&
      this.novoMomento.metodos.length > 0
    ) {
      this.formData.momentosdto.push({ ...this.novoMomento });
      // Limpa para o próximo momento
      this.novoMomento = {
        duracao: 0,
        acaoCognitiva: '',
        avaliacao: '',
        criterioAvaliacao: '',
        metodos: [],
      };
    }
  }

}
