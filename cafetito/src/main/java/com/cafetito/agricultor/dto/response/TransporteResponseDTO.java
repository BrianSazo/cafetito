package com.cafetito.agricultor.dto.response;
import lombok.*;
@Getter @Setter @Builder
public class TransporteResponseDTO {
    private String idTransporte; private String marca; private String color;
    private String linea; private Integer modelo; private Boolean disponible;
    private String tipoPlaca;
}
