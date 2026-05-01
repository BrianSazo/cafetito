package com.cafetito.agricultor.repository;

import com.cafetito.agricultor.entity.AgrTransportista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AgrTransportistaRepository extends JpaRepository<AgrTransportista, Integer> {

    List<AgrTransportista> findByUsuario_NitAgricultorOrderByFechaCreacionDesc(String nitAgricultor);

    boolean existsByCui(String cui);

    @Query("""
        SELECT t FROM AgrTransportista t
        WHERE t.usuario.nitAgricultor = :nit
          AND t.activo = true
          AND (t.disponible = true OR t.pesajeAsociado.idPesaje = :idPesaje)
        """)
    List<AgrTransportista> findDisponiblesPorPesaje(
            @Param("nit") String nit,
            @Param("idPesaje") Integer idPesaje);
}
