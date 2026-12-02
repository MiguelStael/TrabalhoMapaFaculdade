package model;

public class Avaliacao {
    private double nota;
    private String descricao;

    public Avaliacao(String descricao) {
        this.descricao = descricao;
        this.nota = 0.0; // Inicializa com 0
    }

    public double getNota() {
        return nota;
    }

    public String getDescricao() {
        return descricao;
    }

    public void atribuirNota(double nota) {
        if (nota >= 0 && nota <= 10) {
            this.nota = nota;
            System.out.println("Nota " + nota + " atribuída à avaliação " + descricao);
        } else {
            System.out.println("Nota inválida! Deve estar entre 0 e 10.");
        }
    }
}