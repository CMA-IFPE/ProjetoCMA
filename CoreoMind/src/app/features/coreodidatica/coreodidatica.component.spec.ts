import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CoreodidaticaComponent } from './coreodidatica.component';

describe('CoreodidaticaComponent', () => {
  let component: CoreodidaticaComponent;
  let fixture: ComponentFixture<CoreodidaticaComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [CoreodidaticaComponent]
    });
    fixture = TestBed.createComponent(CoreodidaticaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
