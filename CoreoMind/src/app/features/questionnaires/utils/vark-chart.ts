import { Chart } from 'chart.js/auto';

export function renderVarkChart(
  canvas: HTMLCanvasElement,
  dados: { visual: number; auditivo: number; cinestesico: number; leituraEscrita: number }
): Chart {
  const ctx = canvas.getContext('2d');

  if (!ctx) {
    throw new Error('Contexto do canvas não pôde ser obtido');
  }

  return new Chart(ctx, {
    type: 'doughnut',
    data: {
      labels: ['Visual', 'Auditivo', 'Cinestesico', 'Leitura e Escrita'],
      datasets: [
        {
          data: [
            dados.visual,
            dados.auditivo,
            dados.cinestesico,
            dados.leituraEscrita,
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
