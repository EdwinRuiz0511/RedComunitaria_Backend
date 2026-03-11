package com.edwinruiz.redcomunitaria_backend.repository;

import com.edwinruiz.redcomunitaria_backend.entity.EmprendimientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEmprendimientoRepository extends JpaRepository<EmprendimientoEntity, Long> {
}
