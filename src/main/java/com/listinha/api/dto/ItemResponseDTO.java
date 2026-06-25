package com.listinha.api.dto;

import lombok.Data;

@Data
public class ItemResponseDTO {
    private Long id;
    private String nome;
    private Integer quantidade;
    private Double preco;
    private Boolean pego;
}