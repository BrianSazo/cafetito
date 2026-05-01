package com.cafetito.agricultor.service;

import com.cafetito.agricultor.dto.request.CrearTransportistaRequestDTO;
import com.cafetito.agricultor.dto.response.TransportistaResponseDTO;
import com.cafetito.agricultor.entity.AgrTransportista;
import com.cafetito.agricultor.entity.AgrUsuario;
import com.cafetito.agricultor.repository.*;
import com.cafetito.exception.BusinessException;
import com.cafetito.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransportistaService {

    private final AgrTransportistaRepository  transportistaRepo;
    private final AgricultorUsuarioRepository usuarioRepo;

    public List<TransportistaResponseDTO> listar(String username) {
        AgrUsuario u = getUsuario(username);
        return transportistaRepo
                .findByUsuario_NitAgricultorOrderByFechaCreacionDesc(u.getNitAgricultor())
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public TransportistaResponseDTO crear(CrearTransportistaRequestDTO req, String username) {
        AgrUsuario u = getUsuario(username);

        if (transportistaRepo.existsByCui(req.getCui()))
            throw new BusinessException("Ya existe un transportista registrado con el CUI " + req.getCui());

        // RN06 - mínimo 2 palabras con 3+ caracteres
        long palabrasValidas = Arrays.stream(req.getNombreCompleto().trim().split("\\s+"))
                .filter(p -> p.length() >= 3).count();
        if (palabrasValidas < 2)
            throw new BusinessException("Debe colocar un nombre y un apellido como mínimo");

        // FA04 - Menor de edad
        if (Period.between(req.getFechaNacimiento(), LocalDate.now()).getYears() < 18)
            throw new BusinessException("El transportista es menor de edad");

        // FA05 - Licencia vencida
        if (req.getFechaVencLicencia().isBefore(LocalDate.now()))
            throw new BusinessException("La licencia se encuentra vencida");

        AgrTransportista t = new AgrTransportista();
        t.setCui(req.getCui()); t.setUsuario(u);
        t.setNombreCompleto(req.getNombreCompleto());
        t.setFechaNacimiento(req.getFechaNacimiento());
        t.setTipoLicencia(req.getTipoLicencia());
        t.setFechaVencLicencia(req.getFechaVencLicencia());

        return toDTO(transportistaRepo.save(t));
    }

    private AgrUsuario getUsuario(String username) {
        return usuarioRepo.findByUsernameAndActivoTrue(username)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
    }

    private TransportistaResponseDTO toDTO(AgrTransportista t) {
        return TransportistaResponseDTO.builder()
                .idTransportista(t.getIdTransportista()).cui(t.getCui())
                .nombreCompleto(t.getNombreCompleto()).tipoLicencia(t.getTipoLicencia())
                .disponible(t.getDisponible()).build();
    }
}
