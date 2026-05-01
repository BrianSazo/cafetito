export interface LoginRequest { username: string; password: string; }
export interface LoginResponse { token: string; username: string; nombre: string; rol: string; nitAgricultor: string | null; }
export interface RegistroRequest { username: string; password: string; nitAgricultor: string; nombre: string; }
export interface RegistroResponse { username: string; nombre: string; nitAgricultor: string; mensaje: string; }
export enum Rol { AGRICULTOR = 'ROLE_AGRICULTOR', BENEFICIO = 'ROLE_BENEFICIO', PESO_CABAL = 'ROLE_PESOCABAL' }
