package com.cafetito.agricultor.repository;

import com.cafetito.agricultor.entity.AgrCatRol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AgrCatRolRepository extends JpaRepository<AgrCatRol, Integer> {
    Optional<AgrCatRol> findByNombre(String nombre);
}
