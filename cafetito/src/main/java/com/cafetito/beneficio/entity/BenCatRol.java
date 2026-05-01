package com.cafetito.beneficio.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name = "cat_rol", schema = "schema_beneficio")
@Getter @Setter @NoArgsConstructor
public class BenCatRol {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol") private Integer idRol;
    @Column(name = "nombre", nullable = false, unique = true, length = 50) private String nombre;
    @Column(name = "descripcion", length = 100) private String descripcion;
}
