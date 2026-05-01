import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../../../core/services/auth.service';

@Component({
  selector: 'app-registro',
  templateUrl: './registro.component.html',
  styleUrls: ['./registro.component.scss']
})
export class RegistroComponent {
  form: FormGroup;
  loading = false;
  error = '';
  exito = '';
  showPass = false;

  constructor(
    private fb: FormBuilder,
    private auth: AuthService,
    private router: Router
  ) {
    this.form = this.fb.group({
      username: ['', [Validators.required, Validators.minLength(3)]],
      password: ['', [Validators.required, Validators.minLength(6)]],
      nitAgricultor: ['', Validators.required],
      nombre: ['', Validators.required]
    });
  }

  onSubmit(): void {
    if (this.form.invalid) return;
    this.loading = true;
    this.error = '';

    this.auth.registrar(this.form.value).subscribe({
      next: () => {
        this.loading = false;
        this.exito = 'Cuenta creada con éxito. Redirigiendo...';
        // Redirección tras éxito a /auth/login
        setTimeout(() => this.router.navigate(['/auth/login']), 2000);
      },
      error: err => {
        this.loading = false;
        this.error = err.error?.message || 'Error al crear la cuenta';
      }
    });
  }

  // MÉTODO ACTUALIZADO: Para volver al login usando el prefijo /auth
  regresar(): void {
    this.router.navigate(['/auth/login']);
  }

  togglePass(): void {
    this.showPass = !this.showPass;
  }

  isInvalid(f: string): boolean {
    const c = this.form.get(f);
    return !!(c?.invalid && c?.touched);
  }
}