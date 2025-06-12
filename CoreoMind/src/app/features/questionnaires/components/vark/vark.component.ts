import Chart from 'chart.js/auto';
import { Component, AfterViewInit, ViewChild, ElementRef } from '@angular/core';

import { varkQuestions } from './vark-questions';
import { vark } from './vark';
import { VarkService } from '../../services/vark.service';

import { VarkResponse } from '../../interfaces/IVarkResponse';

@Component({
  selector: 'app-vark',
  templateUrl: './vark.component.html',
  styleUrls: ['./vark.component.css'],
})
export class VarkComponent implements AfterViewInit {
  questions = varkQuestions;
  currentQuestionIndex = 0;
  varkAnswers: vark = new vark(0, 0, 0, 0);
  answers: UserAnswer[] = [];
  isCompleted = false;
  isLoading: boolean = false;

  estiloDominante: string = '';

  @ViewChild('doughnutChartCanvas')
  doughnutChartCanvas!: ElementRef<HTMLCanvasElement>;
  doughnutChart: any;

  constructor(private varkService: VarkService) {}

  answerQuestion(selectedOption: string) {
    const currentQuestion = this.questions[this.currentQuestionIndex];
    this.answers.push({ questionId: currentQuestion.id, selectedOption });

    if (this.currentQuestionIndex < this.questions.length - 1) {
      this.currentQuestionIndex++;
    } else {
      this.isCompleted = true;
      setTimeout(() => this.showResults(), 0);
    }
  }

  showResults() {
    const resultCounts = this.varkService.calculateResults(this.answers);
    this.isLoading = true;

    this.varkService.enviarQuestionario(this.answers, resultCounts).subscribe({
      next: (response: VarkResponse) => {
        this.estiloDominante = response.estilo;
        this.varkAnswers = this.varkService.createVarkInstance(resultCounts);
        this.renderDoughnutChart(resultCounts);
        this.isLoading = false;

        // TODO: Estudar se vale a pena trocar esse alert por `MatSnackBar` do Angular Material
        //alert('Questionário enviado com sucesso!');
        console.log('Questionário VARK enviado com sucesso!');
        console.log('Resultado recebido do backend:', response);
      },
      error: (err) => {
        this.isLoading = false;
        console.error('Erro ao enviar questionário VARK:', err);
        // TODO: Estudar se vale a pena trocar esse alert por `MatSnackBar` do Angular Material
        alert('Erro ao enviar o questionário. Tente novamente mais tarde.');
      },
    });
  }

  renderDoughnutChart(resultCounts: any) {
    if (this.doughnutChart) {
      this.doughnutChart.destroy();
    }

    const data = {
      labels: ['Visual', 'Auditivo', 'Sinestésico', 'Leitura/Escrita'],
      datasets: [
        {
          label: 'Estilos de Aprendizagem',
          data: [
            resultCounts.Visual,
            resultCounts.Auditivo,
            resultCounts.Sinestesico,
            resultCounts.LeituraEscrita,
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
        data,
        options: {
          responsive: true,
          plugins: {
            legend: { position: 'top' },
          },
        },
      });
    } else {
      console.error('Não foi possível obter o contexto do canvas.');
    }
  }

  ngAfterViewInit() {
    if (!this.doughnutChartCanvas) {
      console.error('Elemento canvas não encontrado!');
    }
  }
}

interface UserAnswer {
  questionId: number;
  selectedOption: string;
}
