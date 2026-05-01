package com.cafetito.agricultor.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "pesaje", schema = "schema_agricultor")
@Getter @Setter @NoArgsConstructor
public class AgrPesaje {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pesaje") private Integer idPesaje;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nit_agricultor", referencedColumnName = "nit_agricultor", nullable = false)
    private AgrUsuario usuario;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_medida_peso", nullable = false) private AgrCatMedidaPeso medidaPeso;
    @Column(name = "peso_total_actual", nullable = false, precision = 10, scale = 2)
    private BigDecimal pesoTotalActual = BigDecimal.ZERO;
    @Column(name = "cant_parcialidades", nullable = false) private Integer cantParcialidades = 0;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_estado", nullable = false) private AgrEstadoPesaje estado;
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    @Column(name = "fecha_envio") private LocalDateTime fechaEnvio;
}
