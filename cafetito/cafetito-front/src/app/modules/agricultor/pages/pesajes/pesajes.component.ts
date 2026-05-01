import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { PesajeService } from '../../services/pesaje.service';
import { MedidaPeso, Pesaje } from '../../../../shared/models/pesaje.model';
@Component({ selector: 'app-pesajes', templateUrl: './pesajes.component.html', styleUrls: ['./pesajes.component.scss'] })
export class PesajesComponent implements OnInit {
  pesajes: Pesaje[] = []; medidas: MedidaPeso[] = [];
  loadingTabla = false; loadingCrear = false; mostrarForm = false;
  exito = ''; error = '';
  form: FormGroup;
  today = new Date().toLocaleDateString('es-GT');
  constructor(private svc: PesajeService, private fb: FormBuilder, private router: Router) {
    this.form = this.fb.group({ idMedidaPeso: [null, Validators.required] });
  }
  ngOnInit(): void { this.cargarMedidas(); this.cargar(); }
  cargar(): void { this.loadingTabla = true; this.svc.listar().subscribe({ next: d => { this.pesajes = d; this.loadingTabla = false; }, error: () => this.loadingTabla = false }); }
  cargarMedidas(): void { this.svc.medidas().subscribe({ next: d => this.medidas = d }); }
  abrirForm(): void { this.mostrarForm = true; this.exito = ''; this.error = ''; this.form.reset(); }
  cancelar(): void { this.mostrarForm = false; this.form.reset(); }
  crear(): void {
    if (this.form.invalid) return;
    this.loadingCrear = true; this.error = '';
    this.svc.crear(this.form.value).subscribe({
      next: () => { this.loadingCrear = false; this.mostrarForm = false; this.exito = 'El pesaje se ha creado con éxito'; this.form.reset(); this.cargar(); setTimeout(() => this.exito = '', 4000); },
      error: err => { this.loadingCrear = false; this.error = err.error?.message || 'Error al crear el pesaje'; }
    });
  }
  verDetalle(idPesaje: number): void { this.router.navigate(['/agricultor/pesajes', idPesaje, 'parcialidades']); }
  estadoClass(e: string): string { const m: Record<string,string> = { 'Sin Cuenta Creada':'sin-cuenta','Cuenta Creada':'cuenta-creada','Cuenta Abierta':'cuenta-abierta','Pesaje Iniciado':'pesaje-iniciado','Pesaje Finalizado':'pesaje-finalizado','Cuenta Cerrada':'cuenta-cerrada','Cuenta Confirmada':'cuenta-confirmada' }; return m[e] ?? 'sin-cuenta'; }
  isInvalid(f: string): boolean { const c = this.form.get(f); return !!(c?.invalid && c?.touched); }
}
