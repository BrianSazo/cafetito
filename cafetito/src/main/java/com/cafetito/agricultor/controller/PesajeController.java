package com.cafetito.agricultor.controller;

import com.cafetito.agricultor.dto.request.CrearPesajeRequestDTO;
import com.cafetito.agricultor.dto.response.MedidaPesoResponseDTO;
import com.cafetito.agricultor.dto.response.PesajeResponseDTO;
import com.cafetito.agricultor.service.PesajeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/agricultor/pesajes") @RequiredArgsConstructor
public class PesajeController {
    private final PesajeService svc;

    @GetMapping
    public ResponseEntity<List<PesajeResponseDTO>> listar(@AuthenticationPrincipal UserDetails u) {
        return ResponseEntity.ok(svc.listar(u.getUsername()));
    }

    @PostMapping
    public ResponseEntity<PesajeResponseDTO> crear(@Valid @RequestBody CrearPesajeRequestDTO req,
            @AuthenticationPrincipal UserDetails u) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(req, u.getUsername()));
    }

    @GetMapping("/medidas")
    public ResponseEntity<List<MedidaPesoResponseDTO>> medidas() {
        return ResponseEntity.ok(svc.listarMedidas());
    }
}
