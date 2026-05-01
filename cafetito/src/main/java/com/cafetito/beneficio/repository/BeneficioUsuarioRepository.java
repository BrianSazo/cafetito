package com.cafetito.beneficio.repository;
import com.cafetito.beneficio.entity.BenUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface BeneficioUsuarioRepository extends JpaRepository<BenUsuario, Integer> {
    Optional<BenUsuario> findByUsernameAndActivoTrue(String username);
}
