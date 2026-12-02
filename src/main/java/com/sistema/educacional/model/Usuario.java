package com.sistema.educacional.model;

/**
 * Classe abstrata que representa um usuário do sistema.
 * Contém os atributos comuns e validações básicas (Fase 1).
 */
public abstract class Usuario implements Autenticacao, Relatorio {
    protected String nome;
    protected String login;
    protected String senha;

    public Usuario(String nome, String login, String senha) {
        setNome(nome);
        this.login = login;
        this.senha = senha;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio ou nulo");
        }
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        if (login == null || senha == null) {
            return false;
        }
        return this.login.equals(login) && this.senha.equals(senha);
    }
}