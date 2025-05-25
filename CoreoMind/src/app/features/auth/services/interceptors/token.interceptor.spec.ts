import { TestBed } from '@angular/core/testing';
import {
  HTTP_INTERCEPTORS,
  HttpClient,
  HttpClientModule,
} from '@angular/common/http';
import {
  HttpClientTestingModule,
  HttpTestingController,
} from '@angular/common/http/testing';
import { TokenInterceptor } from './token.interceptor';
import { AuthService } from '../auth.service';
import { environment } from 'src/environments/environment.dev';

describe('Caso de uso (E2E): Interceptador de Tokens', () => {
  let httpMock: HttpTestingController;
  let httpClient: HttpClient;
  let authService: AuthService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, HttpClientModule],
      providers: [
        AuthService,
        { provide: HTTP_INTERCEPTORS, useClass: TokenInterceptor, multi: true },
      ],
    });

    httpMock = TestBed.inject(HttpTestingController);
    httpClient = TestBed.inject(HttpClient);
    authService = TestBed.inject(AuthService);
  });

  afterEach(() => {
    sessionStorage.clear();
    httpMock.verify();
  });

  it('Deve adicionar o header Authorization se o token existir', () => {
    sessionStorage.setItem('token', 'abc123');
    httpClient.get(`${environment.urlBase}/api/v1/teste`).subscribe();

    const req = httpMock.expectOne(`${environment.urlBase}/api/v1/teste`);
    expect(req.request.headers.get('Authorization')).toBe('Bearer abc123');
  });

  it('Não deve adicionar o header se não tiver token', () => {
    httpClient.get(`${environment.urlBase}/api/v1/teste`).subscribe();

    const req = httpMock.expectOne(`${environment.urlBase}/api/v1/teste`);
    expect(req.request.headers.has('Authorization')).toBeFalse();
  });
});
