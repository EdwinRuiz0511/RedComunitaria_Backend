package com.edwinruiz.redcomunitaria_backend.repository;

import com.edwinruiz.redcomunitaria_backend.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
}
