package com.listinha.api.repository;

import com.listinha.api.model.Lista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ListaRepository extends JpaRepository<Lista, Long> {
    List<Lista> findByUsuarioId(Long usuarioId);
}
