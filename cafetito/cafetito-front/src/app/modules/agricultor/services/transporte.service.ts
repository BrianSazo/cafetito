import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Transporte, CrearTransporteRequest, TipoPlaca } from '../../../shared/models/transporte.model';
@Injectable({ providedIn: 'root' })
export class TransporteService {
  private api = `${environment.apiUrl}/agricultor/transportes`;
  constructor(private http: HttpClient) {}
  listar(): Observable<Transporte[]> { return this.http.get<Transporte[]>(this.api); }
  crear(req: CrearTransporteRequest): Observable<Transporte> { return this.http.post<Transporte>(this.api, req); }
  tiposPlaca(): Observable<TipoPlaca[]> { return this.http.get<TipoPlaca[]>(`${this.api}/tipos-placa`); }
}
