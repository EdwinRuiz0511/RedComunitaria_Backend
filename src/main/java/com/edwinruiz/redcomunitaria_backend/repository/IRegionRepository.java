package com.edwinruiz.redcomunitaria_backend.repository;

import com.edwinruiz.redcomunitaria_backend.entity.RegionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IRegionRepository extends JpaRepository<RegionEntity, Long> {
}
