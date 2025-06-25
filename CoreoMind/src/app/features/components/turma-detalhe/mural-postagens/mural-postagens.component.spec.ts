import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MuralPostagensComponent } from './mural-postagens.component';

describe('MuralPostagensComponent', () => {
  let component: MuralPostagensComponent;
  let fixture: ComponentFixture<MuralPostagensComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [MuralPostagensComponent]
    });
    fixture = TestBed.createComponent(MuralPostagensComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
