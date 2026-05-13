package BancoDeDados;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

import model.Cliente;

public class ClienteDAO {

	public boolean cadastrar(Cliente cliente) {
	    String sql = "INSERT INTO clientes (nome, email, senha) VALUES (?, ?, ?)";

	    try {
	        Connection conn = Conexao.conectar();

	        if (conn == null) {
	            JOptionPane.showMessageDialog(null, "Erro: conexão com banco falhou.");
	            return false;
	        }

	        PreparedStatement stmt = conn.prepareStatement(sql);

	        stmt.setString(1, cliente.getNome());
	        stmt.setString(2, cliente.getEmail());
	        stmt.setString(3, cliente.getSenha());

	        stmt.executeUpdate();

	        stmt.close();
	        conn.close();

	        return true;

	    } catch (Exception e) {
	        JOptionPane.showMessageDialog(null, "Erro ao cadastrar cliente: " + e.getMessage());
	        return false;
	    }
	}
}