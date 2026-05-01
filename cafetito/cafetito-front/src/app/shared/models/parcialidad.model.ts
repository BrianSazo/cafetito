export interface Parcialidad { idParcialidad: number; placaTransporte: string; nombreTransportista: string; pesoEnviado: number; tipoMedida: string; fechaRecepcionParcialidad: string | null; fechaCreacion: string; }
export interface CrearParcialidadRequest { pesoEnviado: number; idTransporte: string; idTransportista: number; tipoMedida: string; }
