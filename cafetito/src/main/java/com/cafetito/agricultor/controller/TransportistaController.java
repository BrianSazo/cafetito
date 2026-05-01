package com.cafetito.agricultor.controller;

import com.cafetito.agricultor.dto.request.CrearTransportistaRequestDTO;
import com.cafetito.agricultor.dto.response.TransportistaResponseDTO;
import com.cafetito.agricultor.service.TransportistaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/agricultor/transportistas") @RequiredArgsConstructor
public class TransportistaController {
    private final TransportistaService svc;

    @GetMapping
    public ResponseEntity<List<TransportistaResponseDTO>> listar(@AuthenticationPrincipal UserDetails u) {
        return ResponseEntity.ok(svc.listar(u.getUsername()));
    }

    @PostMapping
    public ResponseEntity<TransportistaResponseDTO> crear(@Valid @RequestBody CrearTransportistaRequestDTO req,
            @AuthenticationPrincipal UserDetails u) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(req, u.getUsername()));
    }
}
