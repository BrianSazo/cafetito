package com.cafetito.agricultor.service;

import com.cafetito.agricultor.dto.request.CrearPesajeRequestDTO;
import com.cafetito.agricultor.dto.response.MedidaPesoResponseDTO;
import com.cafetito.agricultor.dto.response.PesajeResponseDTO;
import com.cafetito.agricultor.entity.AgrPesaje;
import com.cafetito.agricultor.entity.AgrUsuario;
import com.cafetito.agricultor.repository.*;
import com.cafetito.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PesajeService {

    private final AgrPesajeRepository       pesajeRepo;
    private final AgricultorUsuarioRepository usuarioRepo;
    private final AgrCatMedidaPesoRepository  medidaRepo;
    private final AgrEstadoPesajeRepository   estadoRepo;

    public List<PesajeResponseDTO> listar(String username) {
        AgrUsuario u = getUsuario(username);
        return pesajeRepo.findByUsuario_NitAgricultorOrderByFechaCreacionDesc(u.getNitAgricultor())
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public PesajeResponseDTO crear(CrearPesajeRequestDTO req, String username) {
        AgrUsuario u = getUsuario(username);
        var medida   = medidaRepo.findById(req.getIdMedidaPeso())
                .orElseThrow(() -> new ResourceNotFoundException("Medida de peso no encontrada"));
        var estado   = estadoRepo.findByNombre("Sin Cuenta Creada")
                .orElseThrow(() -> new ResourceNotFoundException("Estado no encontrado"));

        AgrPesaje p = new AgrPesaje();
        p.setUsuario(u); p.setMedidaPeso(medida); p.setEstado(estado);
        return toDTO(pesajeRepo.save(p));
    }

    public List<MedidaPesoResponseDTO> listarMedidas() {
        return medidaRepo.findByActivoTrue().stream()
                .map(m -> MedidaPesoResponseDTO.builder()
                        .idMedida(m.getIdMedida()).nombre(m.getNombre())
                        .abreviatura(m.getAbreviatura()).build())
                .toList();
    }

    private AgrUsuario getUsuario(String username) {
        return usuarioRepo.findByUsernameAndActivoTrue(username)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
    }

    private PesajeResponseDTO toDTO(AgrPesaje p) {
        return PesajeResponseDTO.builder()
                .idPesaje(p.getIdPesaje()).estado(p.getEstado().getNombre())
                .medidaPeso(p.getMedidaPeso().getNombre())
                .abreviatura(p.getMedidaPeso().getAbreviatura())
                .pesoTotalActual(p.getPesoTotalActual())
                .cantParcialidades(p.getCantParcialidades())
                .fechaCreacion(p.getFechaCreacion()).fechaEnvio(p.getFechaEnvio())
                .nitAgricultor(p.getUsuario().getNitAgricultor()).build();
    }
}
