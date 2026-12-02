package com.sistema.educacional.model;

/**
 * Classe que representa um Professor no sistema.
 * Implementa Autenticacao e Relatorio.
 */
public class Professor extends Usuario implements Autenticacao, Relatorio {

    private String especialidade;
    private String registro;

    public Professor(String nome, String login, String senha, String especialidade, String registro) {
        super(nome, login, senha);
        setEspecialidade(especialidade);
        setRegistro(registro);
    }

    public void setRegistro(String registro) {
        if (registro == null || registro.trim().isEmpty()) {
            throw new IllegalArgumentException("Registro não pode ser vazio ou nulo");
        }
        this.registro = registro;
    }

    public void setEspecialidade(String especialidade) {
        if (especialidade == null || especialidade.trim().isEmpty()) {
            throw new IllegalArgumentException("Especialidade não pode ser vazia ou nula");
        }
        this.especialidade = especialidade;
    }

    public String getRegistro() {
        return registro;
    }

    public String getEspecialidade() {
        return especialidade;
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
        System.out.println("=== RELATÓRIO DE PROFESSOR ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Especialidade: " + especialidade);
        System.out.println("Registro: " + registro);
        System.out.println("===============================");
    }
}