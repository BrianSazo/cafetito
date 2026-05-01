package com.cafetito.agricultor.dto.request;
import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class CrearTransporteRequestDTO {
    @NotNull private Integer idTipoPlaca;
    @NotBlank @Pattern(regexp = "^[0-9]{3}[A-Z]{3}$", message = "Formato de placa incorrecto, ej: 000AAA")
    private String placa;
    @NotBlank private String marca;
    @NotBlank private String color;
    @NotBlank private String linea;
    @NotNull @Min(value = 1980, message = "El modelo no puede ser anterior a 1980")
    private Integer modelo;
}
