import { ComponentFixture, TestBed } from '@angular/core/testing';

import { QuestionariosInfoComponent } from './questionarios-info.component';

describe('QuestionariosInfoComponent', () => {
  let component: QuestionariosInfoComponent;
  let fixture: ComponentFixture<QuestionariosInfoComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [QuestionariosInfoComponent]
    });
    fixture = TestBed.createComponent(QuestionariosInfoComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
