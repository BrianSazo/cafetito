package com.cafetito.agricultor.repository;

import com.cafetito.agricultor.entity.AgrPesaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AgrPesajeRepository extends JpaRepository<AgrPesaje, Integer> {
    List<AgrPesaje> findByUsuario_NitAgricultorOrderByFechaCreacionDesc(String nitAgricultor);
}
