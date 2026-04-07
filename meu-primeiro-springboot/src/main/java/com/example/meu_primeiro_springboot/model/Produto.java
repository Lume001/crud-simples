package com.example.meu_primeiro_springboot.model;

import jakarta.persistence.*;

@Entity
@Table(name="produtos")
public class Produto{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Double price;

    public Produto() {
    }

    public Produto( String nome, Double price) {
        this.nome = nome;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
