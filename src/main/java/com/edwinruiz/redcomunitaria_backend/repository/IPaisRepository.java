package com.edwinruiz.redcomunitaria_backend.repository;

import com.edwinruiz.redcomunitaria_backend.entity.PaisEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPaisRepository extends JpaRepository<PaisEntity, Long> {
}
