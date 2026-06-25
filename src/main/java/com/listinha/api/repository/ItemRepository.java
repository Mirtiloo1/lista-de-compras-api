package com.listinha.api.repository;

import com.listinha.api.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByListaId(Long listaId);
}
