import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Pesaje, CrearPesajeRequest, MedidaPeso } from '../../../shared/models/pesaje.model';
@Injectable({ providedIn: 'root' })
export class PesajeService {
  private api = `${environment.apiUrl}/agricultor/pesajes`;
  constructor(private http: HttpClient) {}
  listar(): Observable<Pesaje[]> { return this.http.get<Pesaje[]>(this.api); }
  crear(req: CrearPesajeRequest): Observable<Pesaje> { return this.http.post<Pesaje>(this.api, req); }
  medidas(): Observable<MedidaPeso[]> { return this.http.get<MedidaPeso[]>(`${this.api}/medidas`); }
}
