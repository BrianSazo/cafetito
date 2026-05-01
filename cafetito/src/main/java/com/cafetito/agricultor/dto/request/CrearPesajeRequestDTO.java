package com.cafetito.agricultor.dto.request;
import jakarta.validation.constraints.NotNull;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class CrearPesajeRequestDTO {
    @NotNull(message = "La medida de peso es requerida")
    private Integer idMedidaPeso;
}
