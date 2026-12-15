package com.senai.HelpPet.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    @Enumerated(EnumType.STRING)
    private Especies especie;

    private String raca;

    @Enumerated(EnumType.STRING)
    private Sexo sexo;

    private LocalDate dataNascimento;
    private Double peso;
    private String cor;
    private boolean castrado;

    @Enumerated(EnumType.STRING)
    private Vacinas vacinacao;

    private String observacoes;

    public Animal(){}

    public Animal(Long id, String nome, Especies especie, String raca, Sexo sexo, LocalDate dataNascimento, Double peso, String cor, boolean castrado, Vacinas vacinas, String observacoes) {
        this.id = id;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.sexo = sexo;
        this.dataNascimento = dataNascimento;
        this.peso = peso;
        this.cor = cor;
        this.castrado = castrado;
        this.vacinacao = vacinas;
        this.observacoes = observacoes;
    }

    public Animal(String nome, Especies especie, String raca, Sexo sexo, LocalDate dataNascimento, Double peso, String cor, boolean castrado, Vacinas vacinacao, String observacoes) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.sexo = sexo;
        this.dataNascimento = dataNascimento;
        this.peso = peso;
        this.cor = cor;
        this.castrado = castrado;
        this.vacinacao = vacinacao;
        this.observacoes = observacoes;
    }

    public Animal(Animal a) {
        nome= a.getNome();
        especie = a.getEspecie();
        raca=a.getRaca();
        sexo=a.getSexo();
        dataNascimento=a.getDataNascimento();
        peso=a.getPeso();
        cor=a.getCor();
        castrado=a.isCastrado();
        vacinacao=a.getVacinacao();
        observacoes=a.getObservacoes();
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

    public Especies getEspecie() {
        return especie;
    }

    public void setEspecie(Especies especies) {
        this.especie = especies;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public boolean isCastrado() {
        return castrado;
    }

    public void setCastrado(boolean castrado) {
        this.castrado = castrado;
    }

    public Vacinas getVacinacao() {
        return vacinacao;
    }

    public void setVacinacao(Vacinas vacinacao) {
        this.vacinacao = vacinacao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    @Override
    public String toString() {
        return "Pet{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", especies=" + especie +
                ", raca='" + raca + '\'' +
                ", sexo=" + sexo +
                ", dataNascimentop=" + dataNascimento +
                ", peso=" + peso +
                ", cor='" + cor + '\'' +
                ", castrado=" + castrado +
                ", vacinas=" + vacinacao +
                ", observacoes='" + observacoes + '\'' +
                '}';
    }
}