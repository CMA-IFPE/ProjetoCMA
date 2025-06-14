import { VarkResponse } from './../../interfaces/IVarkResponse';
import { Component, OnInit } from '@angular/core';
import { QuestionnairesService } from '../../services/questionnaires.service';
import { ViewChild, ElementRef } from '@angular/core';
import { Router } from '@angular/router';

import { estilosVarkInfo } from '../../utils/vark-info';
import { renderVarkChart } from '../../utils/chart-utils';

@Component({
  selector: 'app-questionarios-info',
  templateUrl: './questionarios-info.component.html',
  styleUrls: ['./questionarios-info.component.css'],
})
export class QuestionariosInfoComponent implements OnInit {
  questVarkRespondido = false;
  questHonneyRespondido = false;
  estiloVark: VarkResponse;
  estiloHonney = '';
  infoSelecionado = '';

  readonly estilosVarkInfo = estilosVarkInfo;

  @ViewChild('varkMiniChart') varkMiniChart!: ElementRef<HTMLCanvasElement>;
  varkMiniChartInstance: any;

  constructor(
    private questionarioService: QuestionnairesService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.carregarDados();
  }

  carregarDados() {
    this.questionarioService.getQuestionarios().subscribe((res) => {
      this.questVarkRespondido = res.questVack.respondido;
      this.questHonneyRespondido = res.questHonney.respondido;
      this.estiloVark = {
        ...res.questVack,
        visual: res.questVack.visual ?? res.questVack.visuak, // fallback
      };

      // Aguarda o template exibir o canvas para renderizar o gráfico
      if (this.questVarkRespondido) {
        setTimeout(() => this.renderMiniVarkChart(), 0);
      }

      this.estiloHonney = res.questHonney.estiloPuro;
    });
  }

  // Redireciona para o questionário específico
  fazerQuestionario(tipo: 'vark' | 'honney-alonso') {
    console.log('Redirecionando para:', tipo);
    this.router.navigate(['/client', tipo]);
  }

  // ---------------- Específicos Vark ---------------------------

  renderMiniVarkChart() {
    if (this.varkMiniChartInstance) {
      this.varkMiniChartInstance.destroy();
    }

    const canvas = this.varkMiniChart?.nativeElement;

    if (!canvas) {
      console.error('Canvas VARK não encontrado');
      return;
    }

    try {
      this.varkMiniChartInstance = renderVarkChart(canvas, this.estiloVark);
    } catch (error) {
      console.error('Erro ao renderizar gráfico VARK:', error);
    }
  }

  mostrarModalVark = false;

  abrirModalVark() {
    this.mostrarModalVark = true;
  }

  fecharModalVark() {
    this.mostrarModalVark = false;
  }

  // ---------------- Específicos Honney Alonso ---------------------------

  mostrarModalHonney = false;

  abrirModalHonney() {
    this.mostrarModalHonney = true;
  }

  fecharModalHonney() {
    this.mostrarModalHonney = false;
  }
}
