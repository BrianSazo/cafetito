package com.cafetito.agricultor.dto.response;
import lombok.*;
@Getter @Setter @Builder
public class TransportistaResponseDTO {
    private Integer idTransportista; private String cui;
    private String nombreCompleto; private String tipoLicencia; private Boolean disponible;
}
