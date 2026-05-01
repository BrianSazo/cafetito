import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, tap } from 'rxjs';
import { environment } from '../../../environments/environment';
import { LoginRequest, LoginResponse, RegistroRequest, RegistroResponse, Rol } from '../../shared/models/auth.model';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly api = environment.apiUrl;
  private readonly TOKEN_KEY = 'cafetito_token';
  private readonly USER_KEY = 'cafetito_user';

  constructor(private http: HttpClient, private router: Router) {}

  login(req: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.api}/auth/login`, req).pipe(
      tap(res => { localStorage.setItem(this.TOKEN_KEY, res.token); localStorage.setItem(this.USER_KEY, JSON.stringify(res)); })
    );
  }

  registrar(req: RegistroRequest): Observable<RegistroResponse> {
    return this.http.post<RegistroResponse>(`${this.api}/auth/registro`, req);
  }

  logout(): void { localStorage.removeItem(this.TOKEN_KEY); localStorage.removeItem(this.USER_KEY); this.router.navigate(['/login']); }
  getToken(): string | null { return localStorage.getItem(this.TOKEN_KEY); }
  getUser(): LoginResponse | null { const u = localStorage.getItem(this.USER_KEY); return u ? JSON.parse(u) : null; }
  isLoggedIn(): boolean { return !!this.getToken(); }
  getRol(): Rol | null { const u = this.getUser(); return u ? u.rol as Rol : null; }
}
