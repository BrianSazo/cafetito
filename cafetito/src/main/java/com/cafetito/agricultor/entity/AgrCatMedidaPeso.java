package com.cafetito.agricultor.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "cat_medida_peso", schema = "schema_agricultor")
@Getter @Setter @NoArgsConstructor
public class AgrCatMedidaPeso {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_medida") private Integer idMedida;
    @Column(name = "nombre", nullable = false, unique = true, length = 30) private String nombre;
    @Column(name = "abreviatura", nullable = false, length = 10) private String abreviatura;
    @Column(name = "activo", nullable = false) private Boolean activo = true;
}
