import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Parcialidad, CrearParcialidadRequest } from '../../../shared/models/parcialidad.model';
import { Transporte } from '../../../shared/models/transporte.model';
import { Transportista } from '../../../shared/models/transportista.model';
@Injectable({ providedIn: 'root' })
export class ParcialidadService {
  private base = `${environment.apiUrl}/agricultor/pesajes`;
  constructor(private http: HttpClient) {}
  listar(idPesaje: number): Observable<Parcialidad[]> { return this.http.get<Parcialidad[]>(`${this.base}/${idPesaje}/parcialidades`); }
  crear(idPesaje: number, req: CrearParcialidadRequest): Observable<Parcialidad> { return this.http.post<Parcialidad>(`${this.base}/${idPesaje}/parcialidades`, req); }
  transportes(idPesaje: number): Observable<Transporte[]> { return this.http.get<Transporte[]>(`${this.base}/${idPesaje}/parcialidades/transportes`); }
  transportistas(idPesaje: number): Observable<Transportista[]> { return this.http.get<Transportista[]>(`${this.base}/${idPesaje}/parcialidades/transportistas`); }
}
