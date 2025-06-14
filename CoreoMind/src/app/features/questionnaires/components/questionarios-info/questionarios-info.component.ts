import { VarkResponse } from './../../interfaces/IVarkResponse';
import { Component, OnInit } from '@angular/core';
import { QuestionnairesService } from '../../services/questionnaires.service';
import { ViewChild, ElementRef } from '@angular/core';
import { Chart } from 'chart.js/auto';
import { Router } from '@angular/router';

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

  estilosVarkInfo: { [key: string]: string } = {
    Visual:
      'Você aprende melhor por meio de gráficos, diagramas, cores e imagens. Estratégias incluem mapas mentais, vídeos e fluxogramas.',
    Auditivo:
      'Você aprende melhor ouvindo. Estratégias incluem podcasts, discussões e leitura em voz alta.',
    'Leitura e Escrita':
      'Você prefere aprender lendo e escrevendo. Estratégias incluem anotações, listas, resumos e leitura de textos.',
    Cinestésico:
      'Você aprende melhor com experiências práticas. Estratégias incluem simulações, laboratórios e prática física.',
    Multimodal:
      'Você tem um estilo de aprendizado equilibrado entre múltiplas modalidades. Estratégias incluem combinar recursos visuais, auditivos e práticos.',
  };

  constructor(
    private questionarioService: QuestionnairesService,
    private router: Router
  ) {}

  @ViewChild('varkMiniChart') varkMiniChart!: ElementRef<HTMLCanvasElement>;
  varkMiniChartInstance: any;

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

  fazerQuestionario(tipo: 'vark' | 'honney-alonso') {
    console.log('Redirecionando para:', tipo);
    this.router.navigate(['/client', tipo]);
  }

  mostrarInfo(tipo: 'vark' | 'honney') {
    this.infoSelecionado = tipo;
  }

  fecharInfo() {
    this.infoSelecionado = '';
  }

  renderMiniVarkChart() {
    if (this.varkMiniChartInstance) {
      this.varkMiniChartInstance.destroy();
    }

    const ctx = this.varkMiniChart?.nativeElement.getContext('2d');

    if (!ctx) {
      console.error('Canvas VARK não encontrado');
      return;
    }

    this.varkMiniChartInstance = new Chart(ctx, {
      type: 'doughnut',
      data: {
        labels: ['Visual', 'Auditivo', 'Sinestésico', 'Leitura e Escrita'],
        datasets: [
          {
            data: [
              this.estiloVark.visual,
              this.estiloVark.auditivo,
              this.estiloVark.cinestesico,
              this.estiloVark.leituraEscrita,
            ],
            backgroundColor: ['#FF6384', '#36A2EB', '#FFCE56', '#4BC0C0'],
            borderWidth: 1,
          },
        ],
      },
      options: {
        plugins: {
          legend: {
            display: false,
          },
        },
        responsive: false,
        maintainAspectRatio: false,
      },
    });
  }

  mostrarModalVark = false;

  abrirModalVark() {
    this.mostrarModalVark = true;
  }

  fecharModal() {
    this.mostrarModalVark = false;
  }
}
