import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { TransportistaService } from '../../services/transportista.service';
import { Transportista } from '../../../../shared/models/transportista.model';
@Component({ selector: 'app-transportistas', templateUrl: './transportistas.component.html', styleUrls: ['./transportistas.component.scss'] })
export class TransportistasComponent implements OnInit {
  transportistas: Transportista[] = [];
  loadingTabla = false; loadingCrear = false; mostrarForm = false;
  exito = ''; error = '';
  form: FormGroup;
  constructor(private svc: TransportistaService, private fb: FormBuilder) {
    this.form = this.fb.group({ cui: ['', [Validators.required, Validators.pattern(/^[0-9]{13}$/)]], nombreCompleto: ['', Validators.required], fechaNacimiento: ['', Validators.required], tipoLicencia: ['', Validators.required], fechaVencLicencia: ['', Validators.required] });
  }
  ngOnInit(): void { this.cargar(); }
  cargar(): void { this.loadingTabla = true; this.svc.listar().subscribe({ next: d => { this.transportistas = d; this.loadingTabla = false; }, error: () => this.loadingTabla = false }); }
  abrirForm(): void { this.mostrarForm = true; this.exito = ''; this.error = ''; this.form.reset(); }
  cancelar(): void { this.mostrarForm = false; this.form.reset(); }
  crear(): void {
    if (this.form.invalid) return;
    this.loadingCrear = true; this.error = '';
    this.svc.crear(this.form.value).subscribe({
      next: () => { this.loadingCrear = false; this.mostrarForm = false; this.exito = 'El transportista se ha creado con éxito'; this.form.reset(); this.cargar(); setTimeout(() => this.exito = '', 4000); },
      error: err => { this.loadingCrear = false; this.error = err.error?.message || 'Error al crear el transportista'; }
    });
  }
  isInvalid(f: string): boolean { const c = this.form.get(f); return !!(c?.invalid && c?.touched); }
}
