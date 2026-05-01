package com.cafetito.agricultor.service;

import com.cafetito.agricultor.dto.request.CrearParcialidadRequestDTO;
import com.cafetito.agricultor.dto.response.ParcialidadResponseDTO;
import com.cafetito.agricultor.dto.response.TransporteResponseDTO;
import com.cafetito.agricultor.dto.response.TransportistaResponseDTO;
import com.cafetito.agricultor.entity.*;
import com.cafetito.agricultor.repository.*;
import com.cafetito.exception.BusinessException;
import com.cafetito.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParcialidadService {

    private final AgrParcialidadRepository   parcialidadRepo;
    private final AgrPesajeRepository        pesajeRepo;
    private final AgrTransporteRepository    transporteRepo;
    private final AgrTransportistaRepository transportistaRepo;
    private final AgricultorUsuarioRepository usuarioRepo;

    public List<ParcialidadResponseDTO> listar(Integer idPesaje, String username) {
        validarPesaje(idPesaje, username);
        return parcialidadRepo.findByPesaje_IdPesajeOrderByFechaCreacionDesc(idPesaje)
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public ParcialidadResponseDTO crear(Integer idPesaje, CrearParcialidadRequestDTO req, String username) {
        AgrPesaje pesaje = validarPesaje(idPesaje, username);

        // FA06 - Estado debe ser "Cuenta Creada"
        if (!pesaje.getEstado().getNombre().equals("Cuenta Creada"))
            throw new BusinessException("La cuenta se encuentra en estado: '" +
                    pesaje.getEstado().getNombre() + "' no es posible agregar más parcialidades");

        AgrTransporte transporte = transporteRepo.findById(req.getIdTransporte())
                .orElseThrow(() -> new ResourceNotFoundException("Transporte no encontrado"));
        AgrTransportista transportista = transportistaRepo.findById(req.getIdTransportista())
                .orElseThrow(() -> new ResourceNotFoundException("Transportista no encontrado"));

        AgrParcialidad p = new AgrParcialidad();
        p.setPesaje(pesaje); p.setTransporte(transporte);
        p.setTransportista(transportista);
        p.setPesoEnviado(req.getPesoEnviado());
        p.setTipoMedida(req.getTipoMedida());

        transporte.setDisponible(false); transporte.setPesajeAsociado(pesaje);
        transporteRepo.save(transporte);
        transportista.setDisponible(false); transportista.setPesajeAsociado(pesaje);
        transportistaRepo.save(transportista);

        pesaje.setCantParcialidades(pesaje.getCantParcialidades() + 1);
        pesajeRepo.save(pesaje);

        return toDTO(parcialidadRepo.save(p));
    }

    public List<TransporteResponseDTO> transportesDisponibles(Integer idPesaje, String username) {
        AgrUsuario u = getUsuario(username);
        return transporteRepo.findDisponiblesPorPesaje(u.getNitAgricultor(), idPesaje)
                .stream().map(t -> TransporteResponseDTO.builder()
                        .idTransporte(t.getIdTransporte()).marca(t.getMarca())
                        .color(t.getColor()).linea(t.getLinea()).modelo(t.getModelo())
                        .disponible(t.getDisponible()).build()).toList();
    }

    public List<TransportistaResponseDTO> transportistasDisponibles(Integer idPesaje, String username) {
        AgrUsuario u = getUsuario(username);
        return transportistaRepo.findDisponiblesPorPesaje(u.getNitAgricultor(), idPesaje)
                .stream().map(t -> TransportistaResponseDTO.builder()
                        .idTransportista(t.getIdTransportista()).cui(t.getCui())
                        .nombreCompleto(t.getNombreCompleto()).tipoLicencia(t.getTipoLicencia())
                        .disponible(t.getDisponible()).build()).toList();
    }

    private AgrPesaje validarPesaje(Integer idPesaje, String username) {
        AgrUsuario u = getUsuario(username);
        AgrPesaje p = pesajeRepo.findById(idPesaje)
                .orElseThrow(() -> new ResourceNotFoundException("Pesaje no encontrado"));
        if (!p.getUsuario().getNitAgricultor().equals(u.getNitAgricultor()))
            throw new ResourceNotFoundException("Pesaje no encontrado");
        return p;
    }

    private AgrUsuario getUsuario(String username) {
        return usuarioRepo.findByUsernameAndActivoTrue(username)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
    }

    private ParcialidadResponseDTO toDTO(AgrParcialidad p) {
        return ParcialidadResponseDTO.builder()
                .idParcialidad(p.getIdParcialidad())
                .placaTransporte(p.getTransporte().getIdTransporte())
                .nombreTransportista(p.getTransportista().getNombreCompleto())
                .pesoEnviado(p.getPesoEnviado()).tipoMedida(p.getTipoMedida())
                .fechaRecepcionParcialidad(p.getFechaRecepcionParcialidad())
                .fechaCreacion(p.getFechaCreacion()).build();
    }
}
