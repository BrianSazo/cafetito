import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { NavbarComponent } from '../../shared/components/navbar/navbar.component';
import { PesajesComponent } from './pages/pesajes/pesajes.component';
import { TransportesComponent } from './pages/transportes/transportes.component';
import { TransportistasComponent } from './pages/transportistas/transportistas.component';
import { ParcialidadesComponent } from './pages/parcialidades/parcialidades.component';
const routes: Routes = [{
  path: '', component: NavbarComponent,
  children: [
    { path: 'pesajes', component: PesajesComponent },
    { path: 'pesajes/:idPesaje/parcialidades', component: ParcialidadesComponent },
    { path: 'transportes', component: TransportesComponent },
    { path: 'transportistas', component: TransportistasComponent },
    { path: '', redirectTo: 'pesajes', pathMatch: 'full' }
  ]
}];
@NgModule({ imports: [RouterModule.forChild(routes)], exports: [RouterModule] })
export class AgricultorRoutingModule {}
