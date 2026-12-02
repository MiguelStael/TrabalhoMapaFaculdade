package model;

public class Curso {
    private String nome;
    private String codigo;
    private double cargaHoraria;

    public Curso(String nome, String codigo, double cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(double cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public void detalharCurso() {
        System.out.println("Curso: " + nome + ", Código: " + codigo + ", Carga Horária: " + cargaHoraria);
    }
}