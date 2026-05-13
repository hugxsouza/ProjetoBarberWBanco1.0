package view;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import controller.Sistema;
import model.Agenda;
import model.Servico;
import java.awt.Color;

public class TelaServico extends JFrame {

	public TelaServico() {
		getContentPane().setBackground(new Color(0, 0, 255));
		 
        setTitle("Serviços");
        setSize(479, 350);
        getContentPane().setLayout(null);
        
        //RETIREI O 'BUTTONGROP grupo = new ButtonGroup()" QUE TINHA NO OUTRO CODIGO NESSA LINHA, PQ ELE N ESTAVA SERVINDO PRA NADA
        
        JComboBox cmBoxServiço = new JComboBox();
        cmBoxServiço.setModel(new DefaultComboBoxModel(new String[] {"\"Escolha um tipo de corte...\"", "Low fade", "Corte do jaca", "Midlle fade", "Zeca Urubu", "Careca", "Corte americano", "Faz completo chefe", "Barba/Bigode", "Sombrancelha"}));
        cmBoxServiço.setBounds(140, 122, 164, 22);
        getContentPane().add(cmBoxServiço);
        //ADICIONEI O COMOBOX, E RETIREI AS STRINGS DE HORARIO. O COMOBOX É MAIS LEGIVEL E FACIL E TAMBEM REMOVEU
        //O BUG DOS HORARIOS FICAREM EM CIMA DO BTN
        
        JLabel lblTipoServiço = new JLabel("Escolha o serviço/Tipo do Corte");
        lblTipoServiço.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblTipoServiço.setBounds(107, 34, 270, 30);
        getContentPane().add(lblTipoServiço);
        //TAMBEM ESTOU MUDANDO OS NOMES DOS BOTOES ADCIONADOS PARA FICAR MAIS LEGIVEL, POR EX: "JLabel lblTipoServiço"
       
        JButton btnAvançar = new JButton("Avançar");
        btnAvançar.setBounds(298, 255, 120, 30);
        getContentPane().add(btnAvançar);
        
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	
        	//ADIONEI O BOTAO VOLTAR AO MENU CASO O USUARIO NECESSITE.
        	new TelaMenu();
        	dispose();
        	}
        });
        btnVoltar.setBounds(47, 255, 120, 30);
        getContentPane().add(btnVoltar);
        
        btnAvançar.addActionListener(e -> {
        	
            String escolha = cmBoxServiço.getSelectedItem().toString();
            //Captura o que o usuário selecionou no comboBox
            if (escolha.equals("Selecione")) {
                JOptionPane.showMessageDialog(null, "Escolha um serviço!");
                return;
            }
            //**ESSA PARTE É QUE SE O USUARIO NAO ESCOLHEU NADA, ELE SEJA OBRIGADO A ESCOLHER UM SERVIÇO."
            //**Ao escolher um serviço, ele é salvo temporariamente na Agenda para ser exibido depois na tela de sucesso.
            
            
            // ** ESSE CODIGO ABAIXO NÃO IRA FUNCIONAR, POIS NUNCA VAI CAIR EM == NULL,  O COMOBOX SEMPRE TERA ALGO "PRESELECIONADO"
            // ** E É IMPORTANTE MANTER ELE PQ O SITE OU USUARIO PODE SALVAR HORARIO SEM QUERER, ENTAO ATUALIZEI ACIMA
            //if (escolha == null) {
        //JOptionPane.showMessageDialog(null, "Escolha um serviço!");
                //return;
            //}
            Agenda.getAgendaLista().clear();

            Sistema.servicos.clear();
            //CLEAR ELE LIMPA AS ESCOLHAS FEITAS ANTES.
            Sistema.servicos.add(new Servico(escolha));

           //System.out.println("Salvou: " + escolha);
            //COM O 'SISTEMA' ACIMA, ESSE PRINT FICOU MEIO QUE INUTIL.
           
            Agenda.adicionarItem(escolha);
           // Agenda.exibirItens();
            
            
            new TelaCalendario();
            dispose();
        });
 
        setVisible(true);
    }
}