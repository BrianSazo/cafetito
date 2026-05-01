package com.cafetito.auth.service;

import com.cafetito.agricultor.entity.AgrUsuario;
import com.cafetito.agricultor.repository.AgricultorUsuarioRepository;
import com.cafetito.agricultor.repository.AgrCatRolRepository;
import com.cafetito.auth.dto.request.LoginRequestDTO;
import com.cafetito.auth.dto.request.RegistroRequestDTO;
import com.cafetito.auth.dto.response.LoginResponseDTO;
import com.cafetito.auth.dto.response.RegistroResponseDTO;
import com.cafetito.exception.BusinessException;
import com.cafetito.exception.ResourceNotFoundException;
import com.cafetito.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cafetito.agricultor.repository.AgricultorUsuarioRepository;
import com.cafetito.beneficio.repository.BeneficioUsuarioRepository;
import com.cafetito.pesocabal.repository.PesoCabalUsuarioRepository;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager       authManager;
    private final UserDetailsService          userDetailsService;
    private final JwtUtil                     jwtUtil;
    private final PasswordEncoder             passwordEncoder;
    private final AgricultorUsuarioRepository agricultorRepo;
    private final AgrCatRolRepository         catRolRepo;
    private final BeneficioUsuarioRepository  beneficioRepo;
    private final PesoCabalUsuarioRepository  pesoCabalRepo;

    /**
     * CU01 - Login unificado
     * Busca el usuario en los 3 esquemas y devuelve token + rol
     */
    public LoginResponseDTO login(LoginRequestDTO request) {
        try {
            authManager.authenticate(new UsernamePasswordAuthenticationToken(
                    request.getUsername(), request.getPassword()));
        } catch (Exception e) {
            throw new BadCredentialsException("Error al autenticar");
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        String token = jwtUtil.generateToken(userDetails);
        String rol   = userDetails.getAuthorities().iterator().next().getAuthority();

        // Buscar datos adicionales según el rol
        String nombre = "";
        String nit    = null;

        var agr = agricultorRepo.findByUsernameAndActivoTrue(request.getUsername());
        if (agr.isPresent()) {
            nombre = agr.get().getNombre();
            nit    = agr.get().getNitAgricultor();
        } else {
            var ben = beneficioRepo.findByUsernameAndActivoTrue(request.getUsername());
            if (ben.isPresent()) {
                nombre = ben.get().getNombre();
            } else {
                var pc = pesoCabalRepo.findByUsernameAndActivoTrue(request.getUsername());
                if (pc.isPresent()) nombre = pc.get().getNombre();
            }
        }

        return new LoginResponseDTO(token, request.getUsername(), nombre, rol, nit);
    }

    /**
     * CU01 - Registro de nuevo agricultor
     * Solo los agricultores se auto-registran
     */
    @Transactional
    public RegistroResponseDTO registrar(RegistroRequestDTO request) {
        if (agricultorRepo.existsByUsername(request.getUsername())) {
            throw new BusinessException("Ya existe un usuario con ese nombre de usuario");
        }
        if (agricultorRepo.findByNitAgricultor(request.getNitAgricultor()).isPresent()) {
            throw new BusinessException("Ya existe un usuario registrado con ese NIT");
        }

        var rol = catRolRepo.findByNombre("ROLE_AGRICULTOR")
                .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado"));

        AgrUsuario usuario = new AgrUsuario();
        usuario.setUsername(request.getUsername());
        usuario.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        usuario.setNitAgricultor(request.getNitAgricultor());
        usuario.setNombre(request.getNombre());
        usuario.setRol(rol);

        agricultorRepo.save(usuario);

        return new RegistroResponseDTO(
                usuario.getUsername(), usuario.getNombre(),
                usuario.getNitAgricultor(), "Se creó con éxito");
    }
}
