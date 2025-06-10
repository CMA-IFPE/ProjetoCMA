import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

import { vark } from '../components/vark/vark';
import { environment } from 'src/environments/environment.dev';

import { VarkResponse } from '../interfaces/IVarkResponse';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class VarkService {
  public urlBase = environment.urlBase;

  constructor(private http: HttpClient) {}

  calculateResults(answers: UserAnswer[]) {
    const resultCounts = {
      Visual: 0,
      Auditivo: 0,
      Sinestesico: 0,
      LeituraEscrita: 0,
    };

    answers.forEach((answer) => {
      switch (answer.selectedOption) {
        case 'a':
          resultCounts.Visual++;
          break;
        case 'b':
          resultCounts.Auditivo++;
          break;
        case 'c':
          resultCounts.Sinestesico++;
          break;
        default:
          resultCounts.LeituraEscrita++;
      }
    });

    return resultCounts;
  }

  createVarkInstance(resultCounts: any): vark {
    return new vark(
      resultCounts.Visual,
      resultCounts.Auditivo,
      resultCounts.Sinestesico,
      resultCounts.LeituraEscrita
    );
  }

  enviarQuestionario(
    answers: UserAnswer[],
    resultCounts: any
  ): Observable<VarkResponse> {
    const payload: any = {
      visuak: resultCounts.Visual,
      auditivo: resultCounts.Auditivo,
      cinestesico: resultCounts.Sinestesico,
      leituraEscrita: resultCounts.LeituraEscrita,
    };

    answers.forEach((answer) => {
      const numero = answer.questionId;
      const letra = answer.selectedOption.toUpperCase(); // A, B, C ou D

      // Inicializa o objeto da questão se ainda não existir
      const chaveQuestao = `questao${numero}`;
      if (!payload[chaveQuestao]) {
        payload[chaveQuestao] = {
          A: false,
          B: false,
          C: false,
          D: false,
          numeroQuestao: numero,
        };
      }

      // Marca a alternativa escolhida como true
      payload[chaveQuestao][letra] = true;
    });

    return this.http.post<VarkResponse>(
      `${this.urlBase}/api/v1/questionario/vack`,
      payload
    );
  }
}

interface UserAnswer {
  questionId: number;
  selectedOption: string;

}

