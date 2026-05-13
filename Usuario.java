package model;

public abstract class Usuario {

    protected String email;
    protected String senha;

    public Usuario(String email, String senha) {
        this.email = email;
        this.senha = senha;
    }

    public String getEmail() {
        return email;
    }

    public abstract String getInfo();
}