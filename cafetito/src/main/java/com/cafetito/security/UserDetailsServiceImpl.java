package com.cafetito.security;

import com.cafetito.agricultor.repository.AgricultorUsuarioRepository;
import com.cafetito.beneficio.repository.BeneficioUsuarioRepository;
import com.cafetito.pesocabal.repository.PesoCabalUsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AgricultorUsuarioRepository  agricultorRepo;
    private final BeneficioUsuarioRepository   beneficioRepo;
    private final PesoCabalUsuarioRepository   pesoCabalRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Buscar en schema_agricultor
        var agr = agricultorRepo.findByUsernameAndActivoTrue(username);
        if (agr.isPresent()) {
            var u = agr.get();
            return new User(u.getUsername(), u.getPasswordHash(),
                    List.of(new SimpleGrantedAuthority(u.getRol().getNombre())));
        }
        // Buscar en schema_beneficio
        var ben = beneficioRepo.findByUsernameAndActivoTrue(username);
        if (ben.isPresent()) {
            var u = ben.get();
            return new User(u.getUsername(), u.getPasswordHash(),
                    List.of(new SimpleGrantedAuthority(u.getRol().getNombre())));
        }
        // Buscar en schema_peso_cabal
        var pc = pesoCabalRepo.findByUsernameAndActivoTrue(username);
        if (pc.isPresent()) {
            var u = pc.get();
            return new User(u.getUsername(), u.getPasswordHash(),
                    List.of(new SimpleGrantedAuthority(u.getRol().getNombre())));
        }

        throw new UsernameNotFoundException("Usuario no encontrado: " + username);
    }
}
