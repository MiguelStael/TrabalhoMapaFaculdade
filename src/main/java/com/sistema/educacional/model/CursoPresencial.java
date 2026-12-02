package com.sistema.educacional.model;

/**
 * Representa um curso presencial (Fase 4).
 * Sobrescreve detalharCurso() com @Override.
 */
public class CursoPresencial extends Curso {

    private String salaDeAula;

    public CursoPresencial(String nome, String codigo, double cargaHoraria, String salaDeAula) {
        super(nome, codigo, cargaHoraria);
        this.salaDeAula = salaDeAula;
    }

    @Override
    public void detalharCurso() {
        super.detalharCurso();
        System.out.println("Modalidade: Presencial");
        System.out.println("Sala de Aula: " + salaDeAula);
    }

    public String getSalaDeAula() {
        return salaDeAula;
    }
}