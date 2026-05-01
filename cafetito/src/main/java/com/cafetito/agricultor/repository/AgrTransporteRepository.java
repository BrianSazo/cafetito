package com.cafetito.agricultor.repository;

import com.cafetito.agricultor.entity.AgrTransporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AgrTransporteRepository extends JpaRepository<AgrTransporte, String> {

    List<AgrTransporte> findByUsuario_NitAgricultorOrderByFechaCreacionDesc(String nitAgricultor);

    @Query("""
        SELECT t FROM AgrTransporte t
        WHERE t.usuario.nitAgricultor = :nit
          AND t.activo = true
          AND (t.disponible = true OR t.pesajeAsociado.idPesaje = :idPesaje)
        """)
    List<AgrTransporte> findDisponiblesPorPesaje(
            @Param("nit") String nit,
            @Param("idPesaje") Integer idPesaje);
}
