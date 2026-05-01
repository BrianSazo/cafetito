package com.cafetito.agricultor.dto.request;
import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;
import java.math.BigDecimal;
@Getter @Setter
public class CrearParcialidadRequestDTO {
    @NotNull @DecimalMin(value = "1", message = "El peso debe ser mayor a 0")
    private BigDecimal pesoEnviado;
    @NotBlank(message = "El transporte es requerido")
    private String idTransporte;
    @NotNull(message = "El transportista es requerido")
    private Integer idTransportista;
    @NotBlank(message = "El tipo de medida es requerido")
    private String tipoMedida;
}
