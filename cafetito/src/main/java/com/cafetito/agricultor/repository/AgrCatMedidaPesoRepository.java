package com.cafetito.agricultor.repository;

import com.cafetito.agricultor.entity.AgrCatMedidaPeso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AgrCatMedidaPesoRepository extends JpaRepository<AgrCatMedidaPeso, Integer> {
    List<AgrCatMedidaPeso> findByActivoTrue();
}
