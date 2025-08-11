import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AtividadesTabComponent } from './atividades-tab.component';

describe('AtividadesTabComponent', () => {
  let component: AtividadesTabComponent;
  let fixture: ComponentFixture<AtividadesTabComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [AtividadesTabComponent]
    });
    fixture = TestBed.createComponent(AtividadesTabComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
