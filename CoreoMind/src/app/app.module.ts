import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { AppRoutingModule } from './app-routing.module';
import { HTTP_INTERCEPTORS, HttpClientModule } from '@angular/common/http';
import { AppComponent } from './app.component';

import { AuthModule } from './features/auth/auth.module';
import { QuestionnairesModule } from './features/questionnaires/questionnaires.module';
import { TemplateModule } from './features/template/template.module';
import { ChoreographiesModule } from './features/choreographies/choreographies.module';

import { LayoutComponent } from './features/components/layout/layout.component';
import { HomeComponent } from './features/components/home/home.component';
import { LobbyComponent } from './features/components/lobby/lobby.component';
import { TokenInterceptor } from './features/auth/services/interceptors/token.interceptor';
import { EntrarTurmaComponent } from './features/components/entrar-turma/entrar-turma.component';

@NgModule({
  declarations: [AppComponent, LayoutComponent, HomeComponent, LobbyComponent, EntrarTurmaComponent],
  imports: [
    BrowserModule,
    HttpClientModule,
    AppRoutingModule,
    FormsModule,
    TemplateModule,
    AuthModule,
    QuestionnairesModule,
    ChoreographiesModule,
  ],
  providers: [
    { provide: HTTP_INTERCEPTORS, useClass: TokenInterceptor, multi: true },
  ],
  bootstrap: [AppComponent],
})
export class AppModule {}
