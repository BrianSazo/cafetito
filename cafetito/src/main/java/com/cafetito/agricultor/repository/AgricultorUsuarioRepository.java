package com.cafetito.agricultor.repository;

import com.cafetito.agricultor.entity.AgrUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AgricultorUsuarioRepository extends JpaRepository<AgrUsuario, Integer> {
    Optional<AgrUsuario> findByUsernameAndActivoTrue(String username);
    Optional<AgrUsuario> findByNitAgricultor(String nitAgricultor);
    boolean existsByUsername(String username);
}
