export interface Transporte { idTransporte: string; marca: string; color: string; linea: string; modelo: number; disponible: boolean; tipoPlaca: string; }
export interface CrearTransporteRequest { idTipoPlaca: number; placa: string; marca: string; color: string; linea: string; modelo: number; }
export interface TipoPlaca { idTipoPlaca: number; nombre: string; }
