package com.cafetito.agricultor.repository;

import com.cafetito.agricultor.entity.AgrCatTipoPlaca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AgrCatTipoPlacaRepository extends JpaRepository<AgrCatTipoPlaca, Integer> {
    List<AgrCatTipoPlaca> findByActivoTrue();
}
