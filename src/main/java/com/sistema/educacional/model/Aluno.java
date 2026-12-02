package com.sistema.educacional.model;

/**
 * Classe que representa um Aluno no sistema.
 * Implementa Autenticacao e Relatorio.
 */
public class Aluno extends Usuario implements Autenticacao, Relatorio {

    private String matricula;
    private String curso;

    public Aluno(String nome, String login, String senha, String matricula, String curso) {
        super(nome, login, senha);
        setMatricula(matricula);
        setCurso(curso);
    }

    public void setMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("Matrícula não pode ser vazia ou nula");
        }
        this.matricula = matricula;
    }

    public void setCurso(String curso) {
        if (curso == null || curso.trim().isEmpty()) {
            throw new IllegalArgumentException("Curso não pode ser vazio ou nulo");
        }
        this.curso = curso;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        if (login == null || senha == null) {
            return false;
        }
        return this.login.equals(login) && this.senha.equals(senha);
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("=== RELATÓRIO DE ALUNO ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso: " + curso);
        System.out.println("===========================");
    }
}