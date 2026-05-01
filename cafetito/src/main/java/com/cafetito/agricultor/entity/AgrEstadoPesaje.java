package com.cafetito.agricultor.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "estado_pesaje", schema = "schema_agricultor")
@Getter @Setter @NoArgsConstructor
public class AgrEstadoPesaje {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estado") private Integer idEstado;
    @Column(name = "nombre", nullable = false, unique = true, length = 30) private String nombre;
    @Column(name = "descripcion") private String descripcion;
}
