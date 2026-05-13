package BancoDeDados;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class Conexao {
//jdbc:mysql://localhost:3306/flamengo
    private static final String URL = "jdbc:mysql://localhost:3306/freshcutapp";
    private static final String USUARIO = "root";
    private static final String SENHA = "flamengo";

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}