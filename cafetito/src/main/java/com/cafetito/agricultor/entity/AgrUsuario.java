package com.cafetito.agricultor.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "usuario", schema = "schema_agricultor")
@Getter @Setter @NoArgsConstructor
public class AgrUsuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario") private Integer idUsuario;
    @Column(name = "username", nullable = false, unique = true, length = 50) private String username;
    @Column(name = "password_hash", nullable = false, length = 255) private String passwordHash;
    @Column(name = "nit_agricultor", nullable = false, unique = true, length = 20) private String nitAgricultor;
    @Column(name = "nombre", nullable = false, length = 100) private String nombre;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_rol", nullable = false) private AgrCatRol rol;
    @Column(name = "activo", nullable = false) private Boolean activo = true;
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();
}
