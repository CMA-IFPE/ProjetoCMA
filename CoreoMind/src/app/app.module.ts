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
import { TurmaDetalheComponent } from './features/components/turma-detalhe/turma-detalhe/turma-detalhe.component';
import { AlunosTabComponent } from './features/components/turma-detalhe/alunos-tab/alunos-tab.component';
import { AtividadesTabComponent } from './features/components/turma-detalhe/atividades-tab/atividades-tab.component';
import { MuralPostagensComponent } from './features/components/turma-detalhe/mural-postagens/mural-postagens.component';
import { ComentarioPostagemComponent } from './features/components/turma-detalhe/comentario-postagem/comentario-postagem.component';
import { CoreodidaticaComponent } from './features/coreodidatica/coreodidatica.component';

@NgModule({
  declarations: [AppComponent, LayoutComponent, HomeComponent, LobbyComponent, EntrarTurmaComponent, TurmaDetalheComponent, AlunosTabComponent, AtividadesTabComponent, MuralPostagensComponent, ComentarioPostagemComponent, CoreodidaticaComponent],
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
