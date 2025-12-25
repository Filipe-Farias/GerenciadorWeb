package com.api.GerenciadorTeste.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descricao;
    private String prioridade;

    public Tarefa(){}

    public String getPrioridade() {return prioridade;}
    public void setPrioridade(String prioridade) {this.prioridade = prioridade;}
    public String getDescricao() {return descricao;}
    public void setDescricao(String descricao) {this.descricao = descricao;}
    public void setId(Long id) {this.id = id;}
    public Long getId() {return id;}
}
