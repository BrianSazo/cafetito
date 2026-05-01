package com.cafetito.agricultor.controller;

import com.cafetito.agricultor.dto.request.CrearTransporteRequestDTO;
import com.cafetito.agricultor.dto.response.TipoPlacaResponseDTO;
import com.cafetito.agricultor.dto.response.TransporteResponseDTO;
import com.cafetito.agricultor.service.TransporteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/agricultor/transportes") @RequiredArgsConstructor
public class TransporteController {
    private final TransporteService svc;

    @GetMapping
    public ResponseEntity<List<TransporteResponseDTO>> listar(@AuthenticationPrincipal UserDetails u) {
        return ResponseEntity.ok(svc.listar(u.getUsername()));
    }

    @PostMapping
    public ResponseEntity<TransporteResponseDTO> crear(@Valid @RequestBody CrearTransporteRequestDTO req,
            @AuthenticationPrincipal UserDetails u) {
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(req, u.getUsername()));
    }

    @GetMapping("/tipos-placa")
    public ResponseEntity<List<TipoPlacaResponseDTO>> tipos() {
        return ResponseEntity.ok(svc.listarTipos());
    }
}
