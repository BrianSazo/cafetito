package com.cafetito.auth.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor
public class RegistroResponseDTO {
    private String username;
    private String nombre;
    private String nitAgricultor;
    private String mensaje;
}
