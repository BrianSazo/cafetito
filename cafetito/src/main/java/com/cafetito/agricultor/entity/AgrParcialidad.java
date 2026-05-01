package com.cafetito.agricultor.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "parcialidad", schema = "schema_agricultor")
@Getter @Setter @NoArgsConstructor
public class AgrParcialidad {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parcialidad") private Integer idParcialidad;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pesaje", nullable = false) private AgrPesaje pesaje;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_transporte", nullable = false) private AgrTransporte transporte;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_transportista", nullable = false) private AgrTransportista transportista;
    @Column(name = "peso_enviado", nullable = false, precision = 10, scale = 2)
    private BigDecimal pesoEnviado;
    @Column(name = "tipo_medida", nullable = false, length = 20) private String tipoMedida;
    @Column(name = "fecha_recepcion_parcialidad") private LocalDateTime fechaRecepcionParcialidad;
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();
}
