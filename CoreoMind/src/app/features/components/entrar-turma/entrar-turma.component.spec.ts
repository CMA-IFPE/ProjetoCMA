import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EntrarTurmaComponent } from './entrar-turma.component';

describe('EntrarTurmaComponent', () => {
  let component: EntrarTurmaComponent;
  let fixture: ComponentFixture<EntrarTurmaComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [EntrarTurmaComponent]
    });
    fixture = TestBed.createComponent(EntrarTurmaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
