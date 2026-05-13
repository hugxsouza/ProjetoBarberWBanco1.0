package BancoDeDados;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JOptionPane;

public class AgendamentoDAO {

	public void cadastrar(String nome, String email, String servico, String dia, String horario) {
	        String sql = "INSERT INTO agendamentos "
	                   + "(nome_cliente, email_cliente, servico, dia, horario) "
	                   + "VALUES (?, ?, ?, ?, ?)";

	        try {
	            Connection conn = Conexao.conectar();
	            PreparedStatement stmt = conn.prepareStatement(sql);

	            stmt.setString(1, nome);
	            stmt.setString(2, email);
	            stmt.setString(3, servico);
	            stmt.setString(4, dia);
	            stmt.setString(5, horario);

	            stmt.executeUpdate();

	            stmt.close();
	            conn.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	
	public void excluirPorEmail(String email) {

	    String sql = "DELETE FROM agendamentos WHERE email_cliente = ?";

	    try {
	        Connection conn = Conexao.conectar();

	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setString(1, email);

	        stmt.executeUpdate();

	        stmt.close();
	        conn.close();

	        JOptionPane.showMessageDialog(null, "Agendamento cancelado!");

	    } catch (Exception e) {
	        JOptionPane.showMessageDialog(null, "Erro ao cancelar: " + e.getMessage());
	    }
	}
}

