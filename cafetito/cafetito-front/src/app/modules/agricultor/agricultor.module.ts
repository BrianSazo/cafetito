import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { AgricultorRoutingModule } from './agricultor-routing.module';
import { NavbarComponent } from '../../shared/components/navbar/navbar.component';
import { PesajesComponent } from './pages/pesajes/pesajes.component';
import { TransportesComponent } from './pages/transportes/transportes.component';
import { TransportistasComponent } from './pages/transportistas/transportistas.component';
import { ParcialidadesComponent } from './pages/parcialidades/parcialidades.component';
@NgModule({
  declarations: [NavbarComponent, PesajesComponent, TransportesComponent, TransportistasComponent, ParcialidadesComponent],
  imports: [CommonModule, ReactiveFormsModule, RouterModule, AgricultorRoutingModule]
})
export class AgricultorModule {}
