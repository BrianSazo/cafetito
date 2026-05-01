package com.cafetito.agricultor.dto.response;
import lombok.*; import java.math.BigDecimal; import java.time.LocalDateTime;
@Getter @Setter @Builder
public class PesajeResponseDTO {
    private Integer idPesaje; private String estado; private String medidaPeso;
    private String abreviatura; private BigDecimal pesoTotalActual;
    private Integer cantParcialidades; private LocalDateTime fechaCreacion;
    private LocalDateTime fechaEnvio; private String nitAgricultor;
}
