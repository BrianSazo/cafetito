import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './core/guards/auth.guard';

const routes: Routes = [
  // Redirección inicial al login
  { path: '', redirectTo: 'auth/login', pathMatch: 'full' },

  // Módulo de Autenticación (Lazy Loading)
  {
    path: 'auth',
    loadChildren: () => import('./modules/auth/auth.module').then(m => m.AuthModule)
  },

  // Módulos de Roles (Protegidos por AuthGuard)
  {
    path: 'agricultor',
    canActivate: [AuthGuard],
    loadChildren: () => import('./modules/agricultor/agricultor.module').then(m => m.AgricultorModule)
  },
  {
    path: 'beneficio',
    canActivate: [AuthGuard],
    loadChildren: () => import('./modules/beneficio/beneficio.module').then(m => m.BeneficioModule)
  },
  {
    path: 'peso-cabal',
    canActivate: [AuthGuard],
    loadChildren: () => import('./modules/peso-cabal/peso-cabal.module').then(m => m.PesoCabalModule)
  },

  // Comodín para rutas no encontradas
  { path: '**', redirectTo: 'auth/login' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }