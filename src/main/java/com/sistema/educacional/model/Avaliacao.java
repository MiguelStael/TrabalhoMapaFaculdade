package com.sistema.educacional.model;

/**
 * Classe que representa uma avaliação acadêmica.
 * A nota é alterada exclusivamente via atribuirNota(valor) bloqueando valores fora do intervalo de 0 a 10.
 */
public class Avaliacao implements Relatorio {

    private Double nota;
    private String descricao;

    public Avaliacao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição da avaliação não pode ser vazia ou nula");
        }
        this.descricao = descricao;
        this.nota = 0.0;
    }

    public void atribuirNota(double nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota inválida! Deve estar entre 0 e 10.");
        }
        this.nota = nota;
        System.out.println("Nota " + nota + " atribuída à avaliação " + descricao);
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("=== RELATÓRIO DE AVALIAÇÃO ===");
        System.out.println("Descrição: " + descricao);
        System.out.println("Nota: " + nota);
        System.out.println("==============================");
    }
}