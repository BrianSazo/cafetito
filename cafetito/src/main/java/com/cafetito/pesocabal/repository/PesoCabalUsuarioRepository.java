package com.cafetito.pesocabal.repository;
import com.cafetito.pesocabal.entity.PcUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface PesoCabalUsuarioRepository extends JpaRepository<PcUsuario, Integer> {
    Optional<PcUsuario> findByUsernameAndActivoTrue(String username);
}
