package com.listinha.api.controller;

import com.listinha.api.dto.ItemDTO;
import com.listinha.api.dto.ItemResponseDTO;
import com.listinha.api.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/listas/{listaId}/itens")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping
    public ResponseEntity<ItemResponseDTO> adicionar(
            @PathVariable Long listaId,
            @RequestBody ItemDTO dto) {
        return ResponseEntity.ok(itemService.adicionar(listaId, dto));
    }

    @GetMapping
    public ResponseEntity<List<ItemResponseDTO>> listar(
            @PathVariable Long listaId) {
        return ResponseEntity.ok(itemService.listar(listaId));
    }

    @PatchMapping("/{itemId}/pego")
    public ResponseEntity<ItemResponseDTO> marcarPego(
            @PathVariable Long itemId) {
        return ResponseEntity.ok(itemService.marcarPego(itemId));
    }

    @PatchMapping("/{itemId}/editar")
    public ResponseEntity<ItemResponseDTO> editarItem(
            @PathVariable Long listaId,
            @PathVariable Long itemId,
            @RequestBody ItemDTO dto) {
        return ResponseEntity.ok(itemService.editar(listaId, itemId, dto));
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> deletar(@PathVariable Long itemId) {
        itemService.deletar(itemId);
        return ResponseEntity.noContent().build();
    }
}