import { Component } from '@angular/core';
import { DidaticaResponse } from '../interfaces/didatica-response.interface';

@Component({
  selector: 'app-consultar-didatica',
  templateUrl: './consultar-didatica.component.html',
  styleUrls: ['./consultar-didatica.component.css']
})
export class ConsultarDidaticaComponent {
dados: DidaticaResponse = JSON.parse(sessionStorage.getItem("didatica") || '{}') as DidaticaResponse;
}
 