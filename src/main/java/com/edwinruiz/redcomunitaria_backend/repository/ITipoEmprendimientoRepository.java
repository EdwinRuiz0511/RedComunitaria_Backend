package com.edwinruiz.redcomunitaria_backend.repository;

import com.edwinruiz.redcomunitaria_backend.entity.TipoEmprendimientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITipoEmprendimientoRepository extends JpaRepository<TipoEmprendimientoEntity, Long> {
}
