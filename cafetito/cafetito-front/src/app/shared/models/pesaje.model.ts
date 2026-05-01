export interface Pesaje { idPesaje: number; estado: string; medidaPeso: string; abreviatura: string; pesoTotalActual: number; cantParcialidades: number; fechaCreacion: string; fechaEnvio: string | null; nitAgricultor: string; }
export interface CrearPesajeRequest { idMedidaPeso: number; }
export interface MedidaPeso { idMedida: number; nombre: string; abreviatura: string; }
