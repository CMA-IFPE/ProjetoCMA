import { VarkResponse } from './../../interfaces/IVarkResponse';
import { Component, OnInit } from '@angular/core';
import { QuestionnairesService } from '../../services/questionnaires.service';
import { ViewChild, ElementRef } from '@angular/core';
import { Router } from '@angular/router';

import { estilosVarkInfo } from '../../utils/vark-info';
import { renderVarkChart } from '../../utils/vark-chart';

import { estilosHonneyInfo } from './../../utils/honney-info';
import { renderHonneyChart } from '../../utils/honney-chart';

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
  readonly estilosHonneyInfo = estilosHonneyInfo;

  @ViewChild('varkMiniChart') varkMiniChart!: ElementRef<HTMLCanvasElement>;
  varkMiniChartInstance: any;

  @ViewChild('honneyMiniChart') honneyMiniChart!: ElementRef<HTMLCanvasElement>;
  honneyMiniChartInstance: any;

  honneyDados = { pragmatico: 0, teorico: 0, ativo: 0, reflexivo: 0 };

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

      this.honneyDados = {
        pragmatico: res.questHonney.pragmatico,
        teorico: res.questHonney.teorico,
        ativo: res.questHonney.ativo,
        reflexivo: res.questHonney.referido,
      };

      this.definirEstiloHonneyPersonalizado();

      setTimeout(() => this.renderMiniHonneyChart(), 0);
    });
  }

  // Redireciona para o questionário específico
  fazerQuestionario(tipo: 'vark' | 'honney-alonso') {
    console.log('Redirecionando para:', tipo);
    this.router.navigate(['/client', tipo]);
  }

  // ---------------- Vark ---------------------------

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

  // ---------------- Honney Alonso ---------------------------

  renderMiniHonneyChart() {
    if (this.honneyMiniChartInstance) {
      this.honneyMiniChartInstance.destroy();
    }

    const canvas = this.honneyMiniChart?.nativeElement;

    if (!canvas) {
      console.error('Canvas Honey-Alonso não encontrado');
      return;
    }

    try {
      this.honneyMiniChartInstance = renderHonneyChart(
        canvas,
        this.honneyDados
      );
    } catch (error) {
      console.error('Erro ao renderizar gráfico Honey-Alonso:', error);
    }
  }

  mostrarModalHonney = false;

  abrirModalHonney() {
    this.mostrarModalHonney = true;
  }

  fecharModalHonney() {
    this.mostrarModalHonney = false;
  }

  definirEstiloHonneyPersonalizado() {
    const empatados = this.estiloVark.estiloPuro ?? [];

    if (empatados.length === 1) {
      this.estiloHonney = empatados[0];
    } else if (empatados.length >= 2 && empatados.length <= 3) {
      const chaveComposta = empatados.sort().join('-'); // ex: Ativo-Reflexivo
      this.estiloHonney = this.estilosHonneyInfo[chaveComposta]
        ? chaveComposta
        : 'Multimodal';
    } else {
      this.estiloHonney = 'Multimodal';
    }
  }
}

