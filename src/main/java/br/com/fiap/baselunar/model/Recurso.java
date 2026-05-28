package br.com.fiap.baselunar.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_recurso")
public class Recurso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String tipo;

    private Double nivelAtual;

    private Double capacidadeMaxima;

    private Boolean statusCritico;

    public Recurso() {
    }

    public Recurso(Long id, String nome, String tipo, Double nivelAtual, Double capacidadeMaxima, Boolean statusCritico) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.nivelAtual = nivelAtual;
        this.capacidadeMaxima = capacidadeMaxima;
        this.statusCritico = statusCritico;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Double getNivelAtual() {
        return nivelAtual;
    }

    public void setNivelAtual(Double nivelAtual) {
        this.nivelAtual = nivelAtual;
    }

    public Double getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(Double capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public Boolean getStatusCritico() {
        return statusCritico;
    }

    public void setStatusCritico(Boolean statusCritico) {
        this.statusCritico = statusCritico;
    }
}