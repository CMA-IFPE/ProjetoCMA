import { Component, ViewChild, ElementRef } from '@angular/core';
import { honneyQuestions } from './honney-questions';
import { honney } from './honney';
import { HonneyService } from '../../services/honney.service';
import Chart from 'chart.js/auto';

@Component({
  selector: 'app-honney',
  templateUrl: './honney.component.html',
  styleUrls: ['./honney.component.css'],
})
export class HonneyComponent {
  questoes = honneyQuestions;
  honneyAnswers: honney = new honney(0, 0, 0, 0);
  contadores: { [key: string]: number } = { P: 0, T: 0, A: 0, R: 0 };
  showResults = false;
  estiloDominante: string = '';

  respostasQuestoes: {
    [key: string]: { numeroQuestao: number; resposta: boolean };
  } = {};

  @ViewChild('doughnutChartCanvas')
  doughnutChartCanvas!: ElementRef<HTMLCanvasElement>;
  doughnutChart: Chart | undefined;

  isLoading: boolean = false;

  constructor(private honneyService: HonneyService) {}

  onChange(event: Event, value: string, index: number) {
    const checkbox = event.target as HTMLInputElement;
    this.contadores[value] += checkbox.checked ? 1 : -1;

    const numero = index + 1;
    this.respostasQuestoes[`questao${numero}`] = {
      numeroQuestao: numero,
      resposta: checkbox.checked,
    };
  }

  submit(event: Event) {
    event.preventDefault();
    event.stopPropagation();

    if (!this.honneyService.validateAnswers(this.contadores)) {
      alert('Por favor, selecione ao menos uma resposta.');
      return;
    }

    this.isLoading = true;

    this.honneyAnswers = this.honneyService.calculateHaInstance(
      this.contadores
    );

    const payload: any = {
      pragmatico: this.honneyAnswers.pragmatico,
      teorico: this.honneyAnswers.teorico,
      ativo: this.honneyAnswers.ativo,
      referido: this.honneyAnswers.reflexivo,
    };

    // Preenche as 80 questões no payload
    for (let i = 1; i <= 80; i++) {
      const key = `questao${i}`;
      payload[key] = this.respostasQuestoes[key] || {
        numeroQuestao: i,
        resposta: false, // se não marcada, considera como false
      };
    }

    // Envia para o backend
    this.honneyService.enviarRespostas(payload).subscribe({
      next: (response) => {
        this.estiloDominante = response.estilo;
        this.showResults = true;
        this.isLoading = false;
        setTimeout(() => this.renderDoughnutChart(), 0);
      },
      error: (err) => {
        this.isLoading = false;
        console.error('Erro ao enviar respostas:', err);
        alert('Erro ao enviar os dados.');
      },
    });
  }

  renderDoughnutChart() {
    if (this.doughnutChart) {
      this.doughnutChart.destroy();
    }

    const data = {
      labels: ['Pragmático', 'Teórico', 'Ativo', 'Reflexivo'],
      datasets: [
        {
          label: 'Estilos de Aprendizagem',
          data: [
            this.contadores['P'],
            this.contadores['T'],
            this.contadores['A'],
            this.contadores['R'],
          ],
          backgroundColor: ['#FF6384', '#36A2EB', '#FFCE56', '#4BC0C0'],
          hoverOffset: 4,
        },
      ],
    };

    const context = this.doughnutChartCanvas.nativeElement.getContext('2d');
    if (context) {
      this.doughnutChart = new Chart(context, {
        type: 'doughnut',
        data: data,
        options: {
          responsive: true,
          maintainAspectRatio: true,
          plugins: {
            legend: {
              position: 'top',
            },
          },
        },
      });
    } else {
      console.error('Não foi possível obter o contexto do canvas.');
    }
  }
}
