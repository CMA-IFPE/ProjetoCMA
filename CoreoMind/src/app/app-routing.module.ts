import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { HomeComponent } from './features/components/home/home.component';
import { LoginComponent } from './features/auth/components/login/login.component';
import { SignupComponent } from './features/auth/components/signup/signup.component';
import { ForgotComponent } from './features/auth/components/forgot/forgot.component';
import { LayoutComponent } from './features/components/layout/layout.component';
import { LobbyComponent } from './features/components/lobby/lobby.component';
import { HonneyComponent } from './features/questionnaires/components/honney/honney.component';
import { VarkComponent } from './features/questionnaires/components/vark/vark.component';
import { QuestionariosInfoComponent } from './features/questionnaires/components/questionarios-info/questionarios-info.component';
import { MetaLearningComponent } from './features/choreographies/components/meta-learning/meta-learning.component';
import { DidacticsComponent } from './features/choreographies/components/didactics/didactics.component';

import { authGuard } from './features/auth/services/guards/auth.guard';
import { EntrarTurmaComponent } from './features/components/entrar-turma/entrar-turma.component';
import { TurmaDetalheComponent } from './features/components/turma-detalhe/turma-detalhe/turma-detalhe.component';
import { CriarDidaticaComponent } from './features/choreographies/components/criar-didatica/criar-didatica.component';
import { ConsultarDidaticaComponent } from './features/choreographies/components/consultar-didatica/consultar-didatica.component';

const routes: Routes = [
  { path: '', redirectTo: '/home', pathMatch: 'full' },
  { path: 'home', component: HomeComponent },
  { path: 'login', component: LoginComponent },
  { path: 'signup', component: SignupComponent },
  { path: 'forgotPassword', component: ForgotComponent },
  {
    path: 'client',
    component: LayoutComponent,
    canActivate: [authGuard],
    children: [
      { path: 'honney-alonso', component: HonneyComponent },
      { path: 'vark', component: VarkComponent },
      { path: 'questionarios-info', component: QuestionariosInfoComponent },
      { path: 'meta-aprendizagem', component: MetaLearningComponent },
      { path: 'turma/:codigo/coreografias/didaticas/criar', component: CriarDidaticaComponent },
      { path: 'turma/:codigo/coreografias/didaticas/:didaticaid', component: ConsultarDidaticaComponent },
      { path: 'turma/:codigo/coreografias/didaticas', component: DidacticsComponent },

      { path: 'lobby', component: LobbyComponent },
      { path: 'entrar-turma/:id', component: EntrarTurmaComponent },
      { path: 'turma/:codigo', component: TurmaDetalheComponent },
      { path: '', redirectTo: '/client/lobby', pathMatch: 'full' },
    ],
  },
];

@NgModule({
  imports: [
    RouterModule.forRoot(routes, {
      scrollPositionRestoration: 'enabled',
      anchorScrolling: 'enabled',
    }),
  ],
  exports: [RouterModule],
})
export class AppRoutingModule { }
