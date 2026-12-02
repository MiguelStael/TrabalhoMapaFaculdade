package com.sistema.educacional.model;

/**
 * Classe base para cursos no sistema.
 * Implementa Relatorio.
 * Validações da Fase 1: strings não vazias e carga horária > 0.
 */
public class Curso implements Relatorio {

    protected String nome;
    protected String codigo;
    protected double cargaHoraria;

    public Curso(String nome, String codigo, double cargaHoraria) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do curso não pode ser vazio ou nulo");
        }
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Código do curso não pode ser vazio ou nulo");
        }
        if (cargaHoraria <= 0) {
            throw new IllegalArgumentException("Carga horária deve ser maior que zero");
        }
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do curso não pode ser vazio ou nulo");
        }
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Código do curso não pode ser vazio ou nulo");
        }
        this.codigo = codigo;
    }

    public double getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(double cargaHoraria) {
        if (cargaHoraria <= 0) {
            throw new IllegalArgumentException("Carga horária deve ser maior que zero");
        }
        this.cargaHoraria = cargaHoraria;
    }

    public void detalharCurso() {
        System.out.println("Curso: " + nome + ", Código: " + codigo + ", Carga Horária: " + cargaHoraria);
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("=== RELATÓRIO DE CURSO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Código: " + codigo);
        System.out.println("Carga Horária: " + cargaHoraria + " horas");
        System.out.println("==========================");
    }
}