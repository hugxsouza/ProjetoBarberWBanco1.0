package view;

import javax.swing.*;

import BancoDeDados.AgendamentoDAO;
import controller.Sistema;
import model.Agenda;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class TelaHorario extends JFrame {

    public TelaHorario() {
    	getContentPane().setBackground(new Color(0, 0, 255));

        setTitle("FreshCutApp");
        setSize(500, 350);
        getContentPane().setLayout(null);

        //String d = dia;
        
        
        
        JComboBox comboBox = new JComboBox();
        comboBox.setModel(new DefaultComboBoxModel(new String[] {"\"Selecione um horário\"", "9:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00", "18:00", "19:00", "20:00"}));
        comboBox.setBounds(153, 123, 179, 22);
        getContentPane().add(comboBox);
        //ADCIONEI UM COMOBOX, ASSIM FACILITA A INTERFACE DO USUARIO.
        
        JLabel lblHorario = new JLabel("Escolha seu horario");
        lblHorario.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblHorario.setBounds(165, 36, 150, 30);
        getContentPane().add(lblHorario);
        
        JButton btn = new JButton("Salvar");
        btn.setBounds(343, 250, 120, 30);
        getContentPane().add(btn);
        btn.addActionListener(e -> {

            String horario = comboBox.getSelectedItem().toString();

            if (horario.equals("Selecione")) {
                JOptionPane.showMessageDialog(null, "Escolha um horário!");
                return;
            }

            Agenda.adicionarItem(horario);

            AgendamentoDAO dao = new AgendamentoDAO();
            //ESSA PARTE AQUI SALVA OS AGENDAMENTOS NO BANCO COMO:
            //HORARIO E ASSIM POR DIANTE...
            dao.cadastrar(
                Sistema.clienteLogado.getNome(),
                Sistema.clienteLogado.getEmail(),
                Agenda.getAgendaLista().get(0), // serviço
                Agenda.getAgendaLista().get(1), // dia
                horario
            );

            new TelaSucesso();
            dispose();
        });
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	new TelaServico();
        	dispose();
        	
        	}
        });
        btnVoltar.setBounds(24, 254, 89, 23);
        getContentPane().add(btnVoltar);
        btn.addActionListener(e -> {
        	String valor = comboBox.getSelectedItem().toString();
        	Agenda.adicionarItem(valor);
        	Agenda.exibirItens();
            new TelaSucesso();
            dispose();
        });

        setVisible(true);
    }
}