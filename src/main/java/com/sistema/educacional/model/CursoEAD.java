package com.sistema.educacional.model;

/**
 * Representa um curso EAD (Fase 4).
 * Sobrescreve detalharCurso() com @Override.
 */
public class CursoEAD extends Curso {

    private String plataformaVirtual;

    public CursoEAD(String nome, String codigo, double cargaHoraria, String plataformaVirtual) {
        super(nome, codigo, cargaHoraria);
        this.plataformaVirtual = plataformaVirtual;
    }

    @Override
    public void detalharCurso() {
        super.detalharCurso();
        System.out.println("Modalidade: EAD");
        System.out.println("Plataforma Virtual: " + plataformaVirtual);
    }

    public String getPlataformaVirtual() {
        return plataformaVirtual;
    }
}