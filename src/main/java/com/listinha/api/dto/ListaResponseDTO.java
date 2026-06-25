package com.listinha.api.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ListaResponseDTO {
    private Long id;
    private String nome;
    private LocalDateTime criadoEm;
}