package com.cafetito.agricultor.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name = "transportista", schema = "schema_agricultor")
@Getter @Setter @NoArgsConstructor
public class AgrTransportista {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_transportista") private Integer idTransportista;
    @Column(name = "cui", nullable = false, unique = true, length = 13) private String cui;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nit_agricultor", referencedColumnName = "nit_agricultor", nullable = false)
    private AgrUsuario usuario;
    @Column(name = "nombre_completo", nullable = false, length = 100) private String nombreCompleto;
    @Column(name = "fecha_nacimiento", nullable = false) private LocalDate fechaNacimiento;
    @Column(name = "tipo_licencia", nullable = false, length = 10) private String tipoLicencia;
    @Column(name = "fecha_venc_licencia", nullable = false) private LocalDate fechaVencLicencia;
    @Column(name = "activo", nullable = false) private Boolean activo = true;
    @Column(name = "disponible", nullable = false) private Boolean disponible = true;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pesaje_asociado") private AgrPesaje pesajeAsociado;
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();
}
