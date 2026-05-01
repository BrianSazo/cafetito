import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { TransporteService } from '../../services/transporte.service';
import { TipoPlaca, Transporte } from '../../../../shared/models/transporte.model';
@Component({ selector: 'app-transportes', templateUrl: './transportes.component.html', styleUrls: ['./transportes.component.scss'] })
export class TransportesComponent implements OnInit {
  transportes: Transporte[] = []; tipos: TipoPlaca[] = [];
  loadingTabla = false; loadingCrear = false; mostrarForm = false;
  exito = ''; error = ''; anioActual = new Date().getFullYear();
  form: FormGroup;
  constructor(private svc: TransporteService, private fb: FormBuilder) {
    this.form = this.fb.group({ idTipoPlaca: [null, Validators.required], placa: ['', [Validators.required, Validators.pattern(/^[0-9]{3}[A-Z]{3}$/)]], marca: ['', Validators.required], color: ['', Validators.required], linea: ['', Validators.required], modelo: ['', [Validators.required, Validators.min(1980)]] });
  }
  ngOnInit(): void { this.svc.tiposPlaca().subscribe({ next: d => this.tipos = d }); this.cargar(); }
  cargar(): void { this.loadingTabla = true; this.svc.listar().subscribe({ next: d => { this.transportes = d; this.loadingTabla = false; }, error: () => this.loadingTabla = false }); }
  abrirForm(): void { this.mostrarForm = true; this.exito = ''; this.error = ''; this.form.reset(); }
  cancelar(): void { this.mostrarForm = false; this.form.reset(); }
  crear(): void {
    if (this.form.invalid) return;
    this.loadingCrear = true; this.error = '';
    this.svc.crear(this.form.value).subscribe({
      next: () => { this.loadingCrear = false; this.mostrarForm = false; this.exito = 'El transporte se ha creado con éxito'; this.form.reset(); this.cargar(); setTimeout(() => this.exito = '', 4000); },
      error: err => { this.loadingCrear = false; this.error = err.error?.message || 'Error al crear el transporte'; }
    });
  }
  isInvalid(f: string): boolean { const c = this.form.get(f); return !!(c?.invalid && c?.touched); }
}
