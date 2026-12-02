package com.sistema.educacional.model;

/**
 * Classe que representa um administrador no sistema.
 * Implementa Autenticacao e Relatorio.
 */
public class AdministradorUsuario extends Usuario implements Autenticacao, Relatorio {

    public AdministradorUsuario(String nome, String login, String senha) {
        super(nome, login, senha);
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
        System.out.println("=== RELATÓRIO DE ADMINISTRADOR ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Login: " + getLogin());
        System.out.println("==================================");
    }
}