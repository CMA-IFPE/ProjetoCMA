import { TestBed } from '@angular/core/testing';
import { AuthService } from './auth.service';
import {
  HttpClientTestingModule,
  HttpTestingController,
} from '@angular/common/http/testing';
import { environment } from 'src/environments/environment.dev';

describe('Caso de uso (E2E): Serviço de Autenticação', () => {
  let service: AuthService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
      providers: [AuthService],
    });
    service = TestBed.inject(AuthService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    sessionStorage.clear();
    httpMock.verify();
  });

  it('Deve fazer login e armazenar o token', () => {
    const dummyResponse = { accessToken: '12345', expiresIn: 300 };
    service.login('user', 'pass').subscribe();

    const req = httpMock.expectOne(
      `${environment.urlBase}/api/v1/usuario/login`
    );
    expect(req.request.method).toBe('POST');

    req.flush(dummyResponse);

    expect(sessionStorage.getItem('token')).toBe('12345');
  });

  // it('deve remover o token no logout', () => {
  //   sessionStorage.setItem('token', 'abc');
  //   service.logout();
  //   expect(sessionStorage.getItem('token')).toBeNull();
  // });

  it('Deve retornar true se o token existir', () => {
    sessionStorage.setItem('token', 'abc');
    expect(service.isAuthenticated()).toBeTrue();
  });

  it('Deve retornar false se o token não existir', () => {
    expect(service.isAuthenticated()).toBeFalse();
  });

  it('Deve retornar o token ou null', () => {
    sessionStorage.setItem('token', 'xyz');
    expect(service.getToken()).toBe('xyz');

    sessionStorage.removeItem('token');
    expect(service.getToken()).toBeNull();
  });
});
