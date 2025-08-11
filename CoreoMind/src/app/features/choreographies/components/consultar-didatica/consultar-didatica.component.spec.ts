import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ConsultarDidaticaComponent } from './consultar-didatica.component';

describe('ConsultarDidaticaComponent', () => {
  let component: ConsultarDidaticaComponent;
  let fixture: ComponentFixture<ConsultarDidaticaComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [ConsultarDidaticaComponent]
    });
    fixture = TestBed.createComponent(ConsultarDidaticaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
