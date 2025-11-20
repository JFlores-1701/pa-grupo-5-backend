package com.upc.pa_grupo_cinco_backend.repository;

import com.upc.pa_grupo_cinco_backend.entity.CentroSaludEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CentroSaludRepository extends JpaRepository<CentroSaludEntity, Long> {

    List<CentroSaludEntity> findByTipo(String tipo);
}
