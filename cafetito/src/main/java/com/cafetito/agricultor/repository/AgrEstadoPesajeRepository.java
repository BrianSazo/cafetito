package com.cafetito.agricultor.repository;

import com.cafetito.agricultor.entity.AgrEstadoPesaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AgrEstadoPesajeRepository extends JpaRepository<AgrEstadoPesaje, Integer> {
    Optional<AgrEstadoPesaje> findByNombre(String nombre);
}
