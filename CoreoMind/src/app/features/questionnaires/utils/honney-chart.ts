import { Chart } from 'chart.js/auto';

export function renderHonneyChart(
  canvas: HTMLCanvasElement,
  dados: { pragmatico: number; teorico: number; ativo: number; reflexivo: number }
): Chart {
  const ctx = canvas.getContext('2d');

  if (!ctx) {
    throw new Error('Contexto do canvas não pôde ser obtido');
  }

  return new Chart(ctx, {
    type: 'doughnut',
    data: {
      labels: ['Pragmático', 'Teórico', 'Ativo', 'Reflexivo'],
      datasets: [
        {
          data: [
            dados.pragmatico,
            dados.teorico,
            dados.ativo,
            dados.reflexivo,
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
