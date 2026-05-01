package com.cafetito.agricultor.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "cat_tipo_placa", schema = "schema_agricultor")
@Getter @Setter @NoArgsConstructor
public class AgrCatTipoPlaca {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_placa") private Integer idTipoPlaca;
    @Column(name = "nombre", nullable = false, unique = true, length = 30) private String nombre;
    @Column(name = "activo", nullable = false) private Boolean activo = true;
}
