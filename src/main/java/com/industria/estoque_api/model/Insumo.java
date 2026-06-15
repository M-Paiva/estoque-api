package com.industria.estoque_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Insumo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String nome;
   private String setorRequisitante;
   private int quantidadeEmEstoque;

    // Construtor vazio (Obrigatório para o Spring Boot e o banco de dados funcionarem)
    public Insumo() {
    }

    // Construtor completo (A "fôrma" que o nosso Controller está usando)
    public Insumo(String nome, String setorRequisitante, int quantidadeEmEstoque) {
        this.nome = nome;
        this.setorRequisitante = setorRequisitante;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSetorRequisitante() {
        return setorRequisitante;
    }

    public void setSetorRequisitante(String setorRequisitante) {
        this.setorRequisitante = setorRequisitante;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }
}
