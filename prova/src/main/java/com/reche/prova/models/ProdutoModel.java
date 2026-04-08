package com.reche.prova.models;

import jakarta.persistence.Entity;

@Entity
public class ProdutoModel {

    public Long id ;

    public String nome;

    public String descricao;

    public double preco;

    public String status;

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public ProdutoModel(String status) {
        this.status = status;
    }

    public ProdutoModel(Long id, String nome, String descricao, double preco, String status) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.status = status;
    }
}



