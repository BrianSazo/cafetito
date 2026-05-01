package com.cafetito.agricultor.dto.request;
import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDate;
@Getter @Setter
public class CrearTransportistaRequestDTO {
    @NotBlank @Pattern(regexp = "^[0-9]{13}$", message = "CUI debe contener 13 dígitos")
    private String cui;
    @NotBlank private String nombreCompleto;
    @NotNull private LocalDate fechaNacimiento;
    @NotBlank private String tipoLicencia;
    @NotNull private LocalDate fechaVencLicencia;
}
