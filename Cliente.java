package model;

public class Cliente extends Usuario {

    private String nome;
    //MUDEI A CLASSE CLIENTE, ANTES NÃO HERDAVA NADA DO USUARIO.
    //A FALECIDA CLASSE BARBEIRO JA HERDAVA DE USUARIO.
    
    //ENTAO NÃO FAZIA SENTIDO TER NOME E EMAIL REPETIDOS AQUI, PODERIA TER DUPLICIDADE OU SEGURANÇA FRACA
    //ENTAO APENAS ALTEREI PARA HERDAR DE USUARIO.
    
    public Cliente(String nome, String email, String senha) {
        super(email, senha);
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    
    @Override
    public String getInfo() {
        return "Cliente: " + nome + " | Email: " + email;
        
    }
    
    
    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }
}