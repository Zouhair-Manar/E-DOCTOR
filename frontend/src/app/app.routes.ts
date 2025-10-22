import { Routes } from '@angular/router';
import {LandingPageComponent} from "./landing-page/landing-page.component";
import {LoginFormComponent} from "./login-form/login-form.component";
import {RegistrationFormComponent} from "./registration-form/registration-form.component";
import {AdmindashboardComponent} from "./admindashboard/admindashboard.component";
import {DiagnosticComponent} from "./diagnostic/diagnostic.component";

export const routes: Routes = [
  { path: '', component: LandingPageComponent },              // page d'accueil par défaut
  { path: 'register', component: RegistrationFormComponent },
  { path: 'login', component: LoginFormComponent },
  { path: 'welcome', component: DiagnosticComponent },
  { path: 'admindashboard', component: AdmindashboardComponent}


];
