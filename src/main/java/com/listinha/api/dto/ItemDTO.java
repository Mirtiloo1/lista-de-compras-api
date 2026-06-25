package com.listinha.api.dto;

import lombok.Data;

@Data
public class ItemDTO {
    private String nome;
    private Integer quantidade;
    private Double preco;
}