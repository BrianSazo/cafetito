package com.cafetito.agricultor.service;

import com.cafetito.agricultor.dto.request.CrearTransporteRequestDTO;
import com.cafetito.agricultor.dto.response.TipoPlacaResponseDTO;
import com.cafetito.agricultor.dto.response.TransporteResponseDTO;
import com.cafetito.agricultor.entity.AgrTransporte;
import com.cafetito.agricultor.entity.AgrUsuario;
import com.cafetito.agricultor.repository.*;
import com.cafetito.exception.BusinessException;
import com.cafetito.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Year;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransporteService {

    private final AgrTransporteRepository    transporteRepo;
    private final AgricultorUsuarioRepository usuarioRepo;
    private final AgrCatTipoPlacaRepository  tipoPlacaRepo;

    public List<TransporteResponseDTO> listar(String username) {
        AgrUsuario u = getUsuario(username);
        return transporteRepo
                .findByUsuario_NitAgricultorOrderByFechaCreacionDesc(u.getNitAgricultor())
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public TransporteResponseDTO crear(CrearTransporteRequestDTO req, String username) {
        AgrUsuario u = getUsuario(username);

        if (transporteRepo.existsById(req.getPlaca()))
            throw new BusinessException("Ya existe un transporte registrado con la placa " + req.getPlaca());

        if (req.getModelo() > Year.now().getValue())
            throw new BusinessException("El modelo no puede ser mayor al año actual");

        var tipo = tipoPlacaRepo.findById(req.getIdTipoPlaca())
                .orElseThrow(() -> new ResourceNotFoundException("Tipo de placa no encontrado"));

        AgrTransporte t = new AgrTransporte();
        t.setIdTransporte(req.getPlaca()); t.setUsuario(u); t.setTipoPlaca(tipo);
        t.setMarca(req.getMarca()); t.setColor(req.getColor());
        t.setLinea(req.getLinea()); t.setModelo(req.getModelo());

        return toDTO(transporteRepo.save(t));
    }

    public List<TipoPlacaResponseDTO> listarTipos() {
        return tipoPlacaRepo.findByActivoTrue().stream()
                .map(t -> TipoPlacaResponseDTO.builder()
                        .idTipoPlaca(t.getIdTipoPlaca()).nombre(t.getNombre()).build())
                .toList();
    }

    private AgrUsuario getUsuario(String username) {
        return usuarioRepo.findByUsernameAndActivoTrue(username)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
    }

    private TransporteResponseDTO toDTO(AgrTransporte t) {
        return TransporteResponseDTO.builder()
                .idTransporte(t.getIdTransporte()).marca(t.getMarca())
                .color(t.getColor()).linea(t.getLinea()).modelo(t.getModelo())
                .disponible(t.getDisponible()).tipoPlaca(t.getTipoPlaca().getNombre()).build();
    }
}
