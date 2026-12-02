package model;

public class AdministradorUsuario extends Usuario {
    public AdministradorUsuario(String nome, String login, String senha) {
        super(nome, login, senha);
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }
}