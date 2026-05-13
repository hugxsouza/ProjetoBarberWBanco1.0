package view;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import BancoDeDados.AgendamentoDAO;
import controller.Sistema;
import model.Agenda;

import java.awt.Color;

public class TelaSucesso extends JFrame {

	public TelaSucesso() {
		getContentPane().setBackground(new Color(0, 0, 255));
		 
        setTitle("FreshCutApp");
        setSize(500, 300);
        getContentPane().setLayout(null);
 
        JLabel lblMensagem = new JLabel("Seu serviço foi agendado com sucesso!");
        
        lblMensagem.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblMensagem.setBounds(102, 48, 300, 30);
        getContentPane().add(lblMensagem);
        
        //novo
        String resultado = "Agendamento realizado com sucesso!\n\n"
                + "Cliente: " + Sistema.clienteLogado.getNome() + "\n"
                + "Email: " + Sistema.clienteLogado.getEmail() + "\n"
                + "Serviço: " + Agenda.getAgendaLista().get(0) + "\n"
                + "Dia: " + Agenda.getAgendaLista().get(1) + "\n"
                + "Horário: " + Agenda.getAgendaLista().get(2);
        //ESSA PARTE ELA EXIBE AS INF TODAS QUE O CLIENTE SELECINOU DENTRO DO 'TEXT.AREA'
       
        JTextArea textArea = new JTextArea(resultado);
        textArea.setBackground(new Color(168, 226, 255));
        textArea.setBounds(90, 85, 320, 120);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        getContentPane().add(textArea);
        
        //**ANTIGO
        //String result = Agenda.getAgendaLista().toString();
        //JUNTO COM NOSSA SAUDOSA PROFESSORA, CRIAMOS ESSA STRING ACIMA 'result', PARA MOSTRAR OS RESULTADOS DAS ESCOLHAS...
        //...CLIENTE NA TELA 'SUCESSO'. ELA ADCIONOU EM UM JLANEL.
        
        
        //EU FIZ MUDANÇAS E ALTEREI PARA UM TEXTAREA, FICA MELHOR VISIVELMENTE E MAIS ORGANIZADO.
     
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	
        	//BOTAO VOLTAR ADCIONADO NO CODIGO
        	new TelaHorario();
        	dispose();
        	}
        });
        btnVoltar.setBounds(26, 220, 120, 30);
        getContentPane().add(btnVoltar);
        
        
        JButton btnCancelar = new JButton("Cancelar Agendamento");
        btnCancelar.setBounds(150, 210, 200, 30);
        getContentPane().add(btnCancelar);
        btnCancelar.addActionListener(e -> {

            AgendamentoDAO dao = new AgendamentoDAO();

            dao.excluirPorEmail(Sistema.clienteLogado.getEmail());

            new TelaMenu();
            dispose();
        });
 
        setVisible(true);
    }
}