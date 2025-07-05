import { HonneyResponse } from './../../interfaces/IHonneyResponse';
import { VarkResponse } from './../../interfaces/IVarkResponse';
import { Component, OnInit } from '@angular/core';
import { QuestionnairesService } from '../../services/questionnaires.service';
import { ViewChild, ElementRef } from '@angular/core';
import { Router } from '@angular/router';

import { renderVarkChart } from '../../utils/vark-chart';

import { renderHonneyChart } from '../../utils/honney-chart';

import { estilosVarkInfo as estilosVarkInfoBase } from '../../utils/vark-info';
import { estilosHonneyInfo as estilosHonneyInfoBase } from './../../utils/honney-info';
import { completarCombinacoes } from './../../utils/completar-combinacoes';

@Component({
  selector: 'app-questionarios-info',
  templateUrl: './questionarios-info.component.html',
  styleUrls: ['./questionarios-info.component.css'],
})
export class QuestionariosInfoComponent implements OnInit {
  questVarkRespondido = false;
  questHonneyRespondido = false;
  estiloVark: VarkResponse;
  estiloVarkNome = '';
  estiloHonney: HonneyResponse;
  estiloHonneyNome = '';
  infoSelecionado = '';

  readonly estilosVarkInfo = completarCombinacoes(estilosVarkInfoBase);
  readonly estilosHonneyInfo = completarCombinacoes(estilosHonneyInfoBase);

  @ViewChild('varkMiniChart') varkMiniChart!: ElementRef<HTMLCanvasElement>;
  varkMiniChartInstance: any;

  @ViewChild('honneyMiniChart') honneyMiniChart!: ElementRef<HTMLCanvasElement>;
  honneyMiniChartInstance: any;

  honneyDados = { pragmatico: 0, teorico: 0, ativo: 0, reflexivo: 0 };
  varkDados = { visual: 0, auditivo: 0, cinestesico: 0, leituraEscrita: 0 };

  private mapaAcentosHonney: { [key: string]: string } = {
    Ativo: 'Ativo',
    Teorico: 'Teórico',
    Pragmatico: 'Pragmático',
    Reflexivo: 'Reflexivo',
  };

  private mapaAcentosVark: { [key: string]: string } = {
    Visual: 'Visual',
    Auditivo: 'Auditivo',
    'Leitura e Escrita': 'Leitura e Escrita',
    Cinestesico: 'Cinestésico',
  };

  formatarNomeEstiloHonney(estilo: string): string {
    const partes = estilo.split('-');
    return partes.map((p) => this.mapaAcentosHonney[p] || p).join('-');
  }

  formatarNomeEstiloVark(estilo: string): string {
    const partes = estilo.split('-');
    return partes.map((p) => this.mapaAcentosVark[p] || p).join(' - ');
  }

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
      this.varkDados = {
        visual: res.questVack.Visual,
        auditivo: res.questVack.auditivo,
        cinestesico: res.questVack.Cinestesico,
        leituraEscrita: res.questVack.leituraEscrita,
      };

      this.estiloVarkNome = this.definirEstiloPersonalizado(
        this.estiloVark.estiloPuro,
        this.estilosVarkInfo
      );

      // Aguarda o template exibir o canvas para renderizar o gráfico
      if (this.questVarkRespondido) {
        setTimeout(() => this.renderMiniVarkChart(), 0);
      }

      this.estiloHonney = res.questHonney;
      this.honneyDados = {
        pragmatico: res.questHonney.pragmatico,
        teorico: res.questHonney.teorico,
        ativo: res.questHonney.ativo,
        reflexivo: res.questHonney.referido,
      };

      this.estiloHonneyNome = this.definirEstiloPersonalizado(
        this.estiloHonney.estiloPuro,
        this.estilosHonneyInfo
      );

      if (this.questHonneyRespondido) {
        setTimeout(() => this.renderMiniHonneyChart(), 0);
      }
    });
  }

  // Redireciona para o questionário específico
  fazerQuestionario(tipo: 'vark' | 'honney-alonso') {
    console.log('Redirecionando para:', tipo);
    this.router.navigate(['/client', tipo]);
  }

  definirEstiloPersonalizado(
    estilosEmpatados: string[],
    estilosInfo: { [key: string]: string }
  ): string {
    if (estilosEmpatados.length === 1) {
      return estilosEmpatados[0];
    } else if (estilosEmpatados.length >= 2 && estilosEmpatados.length <= 3) {
      const chaveComposta = estilosEmpatados.sort().join('-');
      console.log(chaveComposta);
      return estilosInfo[chaveComposta] ? chaveComposta : 'Multimodal';
    } else {
      return 'Multimodal';
    }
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
}
