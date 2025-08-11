import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CriarDidaticaComponent } from './criar-didatica.component';

describe('CriarDidaticaComponent', () => {
  let component: CriarDidaticaComponent;
  let fixture: ComponentFixture<CriarDidaticaComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [CriarDidaticaComponent]
    });
    fixture = TestBed.createComponent(CriarDidaticaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
