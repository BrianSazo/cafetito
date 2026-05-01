import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { Transportista, CrearTransportistaRequest } from '../../../shared/models/transportista.model';
@Injectable({ providedIn: 'root' })
export class TransportistaService {
  private api = `${environment.apiUrl}/agricultor/transportistas`;
  constructor(private http: HttpClient) {}
  listar(): Observable<Transportista[]> { return this.http.get<Transportista[]>(this.api); }
  crear(req: CrearTransportistaRequest): Observable<Transportista> { return this.http.post<Transportista>(this.api, req); }
}
