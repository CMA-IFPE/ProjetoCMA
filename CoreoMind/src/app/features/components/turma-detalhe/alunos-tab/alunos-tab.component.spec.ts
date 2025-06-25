import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AlunosTabComponent } from './alunos-tab.component';

describe('AlunosTabComponent', () => {
  let component: AlunosTabComponent;
  let fixture: ComponentFixture<AlunosTabComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [AlunosTabComponent]
    });
    fixture = TestBed.createComponent(AlunosTabComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
