import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ComentarioPostagemComponent } from './comentario-postagem.component';

describe('ComentarioPostagemComponent', () => {
  let component: ComentarioPostagemComponent;
  let fixture: ComponentFixture<ComentarioPostagemComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [ComentarioPostagemComponent]
    });
    fixture = TestBed.createComponent(ComentarioPostagemComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
