package com.cafetito.agricultor.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "transporte", schema = "schema_agricultor")
@Getter @Setter @NoArgsConstructor
public class AgrTransporte {
    @Id @Column(name = "id_transporte", length = 20) private String idTransporte;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nit_agricultor", referencedColumnName = "nit_agricultor", nullable = false)
    private AgrUsuario usuario;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_tipo_placa", nullable = false) private AgrCatTipoPlaca tipoPlaca;
    @Column(name = "marca", nullable = false, length = 50) private String marca;
    @Column(name = "color", nullable = false, length = 30) private String color;
    @Column(name = "linea", nullable = false, length = 50) private String linea;
    @Column(name = "modelo", nullable = false) private Integer modelo;
    @Column(name = "activo", nullable = false) private Boolean activo = true;
    @Column(name = "disponible", nullable = false) private Boolean disponible = true;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pesaje_asociado") private AgrPesaje pesajeAsociado;
    @Column(name = "observaciones") private String observaciones;
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();
}
