package com.cafetito.agricultor.controller;

import com.cafetito.agricultor.dto.request.CrearParcialidadRequestDTO;
import com.cafetito.agricultor.dto.response.*;
import com.cafetito.agricultor.service.ParcialidadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/agricultor/pesajes/{idPesaje}/parcialidades") @RequiredArgsConstructor
public class ParcialidadController {
    private final ParcialidadService svc;

    @GetMapping
    public ResponseEntity<List<ParcialidadResponseDTO>> listar(@PathVariable Integer idPesaje,
            @AuthenticationPrincipal UserDetails u) {
        return ResponseEntity.ok(svc.listar(idPesaje, u.getUsername()));
    }

    @PostMapping
    public ResponseEntity<ParcialidadResponseDTO> crear(@PathVariable Integer idPesaje,
            @Valid @RequestBody CrearParcialidadRequestDTO req, @AuthenticationPrincipal UserDetails u) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(idPesaje, req, u.getUsername()));
    }

    @GetMapping("/transportes")
    public ResponseEntity<List<TransporteResponseDTO>> transportes(@PathVariable Integer idPesaje,
            @AuthenticationPrincipal UserDetails u) {
        return ResponseEntity.ok(svc.transportesDisponibles(idPesaje, u.getUsername()));
    }

    @GetMapping("/transportistas")
    public ResponseEntity<List<TransportistaResponseDTO>> transportistas(@PathVariable Integer idPesaje,
            @AuthenticationPrincipal UserDetails u) {
        return ResponseEntity.ok(svc.transportistasDisponibles(idPesaje, u.getUsername()));
    }
}
