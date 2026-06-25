package com.listinha.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "itens")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private Integer quantidade = 1;

    private Double preco;

    private Boolean pego = false;

    @ManyToOne
    @JoinColumn(name = "lista_id", nullable = false)
    private Lista lista;
}
