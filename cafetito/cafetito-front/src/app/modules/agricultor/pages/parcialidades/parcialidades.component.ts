import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { ParcialidadService } from '../../services/parcialidad.service';
import { Parcialidad } from '../../../../shared/models/parcialidad.model';
import { Transporte } from '../../../../shared/models/transporte.model';
import { Transportista } from '../../../../shared/models/transportista.model';
@Component({ selector: 'app-parcialidades', templateUrl: './parcialidades.component.html', styleUrls: ['./parcialidades.component.scss'] })
export class ParcialidadesComponent implements OnInit {
  idPesaje!: number;
  parcialidades: Parcialidad[] = []; transportes: Transporte[] = []; transportistas: Transportista[] = [];
  loadingTabla = false; loadingCrear = false; mostrarForm = false;
  exito = ''; error = '';
  form: FormGroup;
  constructor(private svc: ParcialidadService, private fb: FormBuilder, private route: ActivatedRoute, private router: Router) {
    this.form = this.fb.group({ pesoEnviado: [null, [Validators.required, Validators.min(1)]], idTransporte: ['', Validators.required], idTransportista: [null, Validators.required], tipoMedida: ['', Validators.required] });
  }
  ngOnInit(): void { this.idPesaje = +this.route.snapshot.paramMap.get('idPesaje')!; this.cargar(); }
  cargar(): void { this.loadingTabla = true; this.svc.listar(this.idPesaje).subscribe({ next: d => { this.parcialidades = d; this.loadingTabla = false; }, error: () => this.loadingTabla = false }); }
  abrirForm(): void {
    this.mostrarForm = true; this.exito = ''; this.error = ''; this.form.reset();
    this.svc.transportes(this.idPesaje).subscribe({ next: d => this.transportes = d });
    this.svc.transportistas(this.idPesaje).subscribe({ next: d => this.transportistas = d });
  }
  cancelar(): void { this.mostrarForm = false; this.form.reset(); }
  crear(): void {
    if (this.form.invalid) return;
    this.loadingCrear = true; this.error = '';
    this.svc.crear(this.idPesaje, this.form.value).subscribe({
      next: () => { this.loadingCrear = false; this.mostrarForm = false; this.exito = 'La parcialidad se ha creado con éxito'; this.form.reset(); this.cargar(); setTimeout(() => this.exito = '', 4000); },
      error: err => { this.loadingCrear = false; this.error = err.error?.message || 'Error al crear la parcialidad'; }
    });
  }
  regresar(): void { this.router.navigate(['/agricultor/pesajes']); }
  isInvalid(f: string): boolean { const c = this.form.get(f); return !!(c?.invalid && c?.touched); }
}
