export interface Transportista { idTransportista: number; cui: string; nombreCompleto: string; tipoLicencia: string; disponible: boolean; }
export interface CrearTransportistaRequest { cui: string; nombreCompleto: string; fechaNacimiento: string; tipoLicencia: string; fechaVencLicencia: string; }
