package com.atomcustom.backend.repository;

import com.atomcustom.backend.model.Curtida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CurtidaRepository extends JpaRepository<Curtida, Long> {
    Optional<Curtida> findByUsuarioIdAndPecaId(Long usuarioId, Long pecaId);
    List<Curtida> findByUsuarioId(Long usuarioId);
    int countByPecaId(Long pecaId);
}
