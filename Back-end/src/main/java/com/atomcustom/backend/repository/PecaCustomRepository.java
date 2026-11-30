package com.atomcustom.backend.repository;

import com.atomcustom.backend.model.CategoriaPeca;
import com.atomcustom.backend.model.PecaCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PecaCustomRepository extends JpaRepository<PecaCustom, Long> {
    List<PecaCustom> findByCategory(CategoriaPeca category);
}
