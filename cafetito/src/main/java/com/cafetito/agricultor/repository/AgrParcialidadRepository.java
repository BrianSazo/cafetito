package com.cafetito.agricultor.repository;

import com.cafetito.agricultor.entity.AgrParcialidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AgrParcialidadRepository extends JpaRepository<AgrParcialidad, Integer> {
    List<AgrParcialidad> findByPesaje_IdPesajeOrderByFechaCreacionDesc(Integer idPesaje);
}
