package com.listinha.api.controller;

import com.listinha.api.dto.ListaDTO;
import com.listinha.api.dto.ListaResponseDTO;
import com.listinha.api.service.ListaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/listas")
@RequiredArgsConstructor
public class ListaController {

    private final ListaService listaService;

    @PostMapping
    public ResponseEntity<ListaResponseDTO> criar(
            @RequestBody ListaDTO dto,
            @AuthenticationPrincipal String email) {
        return ResponseEntity.ok(listaService.criar(dto, email));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ListaResponseDTO> mostrarNome(
         @PathVariable Long id,
            @AuthenticationPrincipal String email) {
        return ResponseEntity.ok(listaService.pegarNome(id));
    }

    @GetMapping
    public ResponseEntity<List<ListaResponseDTO>> listar(
            @AuthenticationPrincipal String email) {
        return ResponseEntity.ok(listaService.listar(email));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id,
            @AuthenticationPrincipal String email) {
        listaService.deletar(id, email);
        return ResponseEntity.noContent().build();
    }
}