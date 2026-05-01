package com.cafetito.auth.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor
public class LoginResponseDTO {
    private String token;
    private String username;
    private String nombre;
    private String rol;
    private String nitAgricultor; // null si no es agricultor
}
