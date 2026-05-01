package com.cafetito.auth.controller;

import com.cafetito.auth.dto.request.LoginRequestDTO;
import com.cafetito.auth.dto.request.RegistroRequestDTO;
import com.cafetito.auth.dto.response.LoginResponseDTO;
import com.cafetito.auth.dto.response.RegistroResponseDTO;
import com.cafetito.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/registro")
    public ResponseEntity<RegistroResponseDTO> registrar(@Valid @RequestBody RegistroRequestDTO req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registrar(req));
    }
}
