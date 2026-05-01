import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../../../core/services/auth.service';
import { Rol } from '../../../../shared/models/auth.model';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent {
  form: FormGroup;
  loading = false;
  error = '';
  showPass = false;

  constructor(
    private fb: FormBuilder,
    private auth: AuthService,
    private router: Router
  ) {
    // Si ya está logueado, redirigir según su rol
    if (this.auth.isLoggedIn()) {
      this.redirect(this.auth.getRol());
    }

    this.form = this.fb.group({
      username: ['', Validators.required],
      password: ['', Validators.required]
    });
  }

  onSubmit(): void {
    if (this.form.invalid) return;
    this.loading = true;
    this.error = '';

    this.auth.login(this.form.value).subscribe({
      next: res => {
        this.loading = false;
        this.redirect(res.rol as Rol);
      },
      error: err => {
        this.loading = false;
        this.error = err.error?.message || 'Error al autenticar';
      }
    });
  }

  private redirect(rol: Rol | null): void {
    if (rol === Rol.AGRICULTOR) this.router.navigate(['/agricultor/pesajes']);
    else if (rol === Rol.BENEFICIO) this.router.navigate(['/beneficio/cuentas']);
    else if (rol === Rol.PESO_CABAL) this.router.navigate(['/peso-cabal/cuentas']);
    else this.router.navigate(['/auth/login']); // Ruta ajustada
  }

  // MÉTODO ACTUALIZADO: Ahora apunta a /auth/registro
  irRegistro(): void {
    this.router.navigate(['/auth/registro']);
  }

  togglePass(): void {
    this.showPass = !this.showPass;
  }

  isInvalid(f: string): boolean {
    const c = this.form.get(f);
    return !!(c?.invalid && c?.touched);
  }
}