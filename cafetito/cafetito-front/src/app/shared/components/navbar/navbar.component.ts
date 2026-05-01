import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';
import { LoginResponse, Rol } from '../../models/auth.model';
@Component({ selector: 'app-navbar', templateUrl: './navbar.component.html', styleUrls: ['./navbar.component.scss'] })
export class NavbarComponent implements OnInit {
  usuario: LoginResponse | null = null;
  tabs: { label: string; ruta: string }[] = [];
  constructor(private auth: AuthService, private router: Router) {}
  ngOnInit(): void {
    this.usuario = this.auth.getUser();
    const rol = this.auth.getRol();
    if (rol === Rol.AGRICULTOR) this.tabs = [
      { label: '📋 Pesajes', ruta: '/agricultor/pesajes' },
      { label: '🚛 Transportes', ruta: '/agricultor/transportes' },
      { label: '👷 Transportistas', ruta: '/agricultor/transportistas' }
    ];
    else if (rol === Rol.BENEFICIO) this.tabs = [
      { label: '🏦 Cuentas', ruta: '/beneficio/cuentas' },
      { label: '🚛 Transportes', ruta: '/beneficio/transportes' },
      { label: '👷 Transportistas', ruta: '/beneficio/transportistas' },
      { label: '🌾 Agricultores', ruta: '/beneficio/agricultores' }
    ];
    else if (rol === Rol.PESO_CABAL) this.tabs = [
      { label: '⚖️ Cuentas', ruta: '/peso-cabal/cuentas' }
    ];
  }
  cerrarSesion(): void { this.auth.logout(); }
  isActive(ruta: string): boolean { return this.router.url.startsWith(ruta); }
}
