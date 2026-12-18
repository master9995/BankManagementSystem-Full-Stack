import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { ShellComponent } from './components/shell/shell.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { ClientsComponent } from './components/clients/clients.component';
import { ResourceComponent } from './components/resource/resource.component';
import { AuthGuard } from './guards/auth.guard';

const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: '', component: ShellComponent, canActivate: [AuthGuard], children: [
    { path: 'dashboard', component: DashboardComponent },
    { path: 'clients', component: ClientsComponent },
    { path: 'persons', component: ResourceComponent, data: { title: 'Personal Details', path: 'persons' } },
    { path: 'transfers', component: ResourceComponent, data: { title: 'Transfers', path: 'transfers' } },
    { path: 'login-logs', component: ResourceComponent, data: { title: 'Login history', path: 'login-logs' } },
    { path: 'users', component: ResourceComponent, data: { title: 'System Users', path: 'users' } },
    { path: 'currencies', component: ResourceComponent, data: { title: 'Currencies', path: 'currencies' } },
    { path: 'countries', component: ResourceComponent, data: { title: 'Countries', path: 'countries' } }
  ]},
  { path: '**', redirectTo: 'login' }
];
@NgModule({ imports: [RouterModule.forRoot(routes)], exports: [RouterModule] })
export class AppRoutingModule {}

