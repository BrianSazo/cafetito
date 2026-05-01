package com.cafetito.agricultor.dto.response;
import lombok.*; import java.math.BigDecimal; import java.time.LocalDateTime;
@Getter @Setter @Builder
public class ParcialidadResponseDTO {
    private Integer idParcialidad; private String placaTransporte;
    private String nombreTransportista; private BigDecimal pesoEnviado;
    private String tipoMedida; private LocalDateTime fechaRecepcionParcialidad;
    private LocalDateTime fechaCreacion;
}
