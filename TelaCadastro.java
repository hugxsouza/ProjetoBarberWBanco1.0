package view;

import javax.swing.*;

import BancoDeDados.ClienteDAO;
import controller.Sistema;
import model.Cliente;
import java.awt.Color;

public class TelaCadastro extends JFrame {

    public TelaCadastro() {
    	getContentPane().setBackground(new Color(0, 0, 240));

        setTitle("Cadastro");
        setSize(502, 305);
        getContentPane().setLayout(null);
        
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setForeground(new Color(255, 255, 255));
        lblNome.setBounds(80, 20, 80, 25);
        getContentPane().add(lblNome);
        
        JTextField txtNome = new JTextField();
        txtNome.setBounds(197, 20, 150, 25);
        getContentPane().add(txtNome);
        //ADCIONADO O CAMPO NOME PARA O CLIENTE DIGITAR E SALVAR.
        //ANTES NÃO CONTINHA, ERAM TODOS SALVOS COMO 'CLIENTE'
  
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setForeground(new Color(255, 255, 255));
        lblEmail.setBounds(80, 58, 80, 25);
        getContentPane().add(lblEmail);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(197, 58, 150, 25);
        getContentPane().add(txtEmail);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setForeground(new Color(255, 255, 255));
        lblSenha.setBounds(80, 109, 80, 25);
        getContentPane().add(lblSenha);

        JPasswordField txtSenha = new JPasswordField();
        txtSenha.setBounds(197, 109, 150, 25);
        getContentPane().add(txtSenha);

        JLabel lblRep = new JLabel("Repita a Senha:");
        lblRep.setForeground(new Color(255, 255, 255));
        lblRep.setBounds(80, 156, 107, 25);
        getContentPane().add(lblRep);

        JPasswordField txtRep = new JPasswordField();
        txtRep.setBounds(196, 156, 150, 25);
        getContentPane().add(txtRep);
        
        JLabel lblImagemEmail = new JLabel("");
        lblImagemEmail.setIcon(new ImageIcon("C:\\Users\\WINDOWS 11\\Downloads\\e-mail.png"));
        lblImagemEmail.setBounds(24, 58, 46, 36);
        getContentPane().add(lblImagemEmail);
        
     
        JButton btn = new JButton("Cadastrar");
        btn.setBounds(196, 214, 120, 30);
        getContentPane().add(btn);
        
        JLabel lblImagemNome = new JLabel("");
        lblImagemNome.setIcon(new ImageIcon("C:\\Users\\WINDOWS 11\\Downloads\\usuario.png"));
        lblImagemNome.setBounds(24, 11, 46, 36);
        getContentPane().add(lblImagemNome);
        
        JLabel lblImagemSenha = new JLabel("");
        lblImagemSenha.setIcon(new ImageIcon("C:\\Users\\WINDOWS 11\\Downloads\\redefinir-senha.png"));
        lblImagemSenha.setBounds(24, 105, 46, 29);
        getContentPane().add(lblImagemSenha);
        
        JLabel lblImagemRepSenha = new JLabel("");
        lblImagemRepSenha.setIcon(new ImageIcon("C:\\Users\\WINDOWS 11\\Downloads\\redefinir-senha.png"));
        lblImagemRepSenha.setBounds(24, 145, 46, 36);
        getContentPane().add(lblImagemRepSenha);
        btn.addActionListener(e -> {
        //ADCIONEI TAMBEM AS LBL ACIMA COM AS IMAGENS NA TELA CADASTRO PARA CRIAR UM VISUAL MAIS CONFORTAVEL.
        	try {
        		String nome = txtNome.getText();
        		
        		//CRIEI UM JLABEL ACIMA PARA O USUARIO DIGITAR SEU NOME
        		//AQUI EM BAIXO NESSA PARTE EU APENAS ADICIONEI A STRING NOME PARA FICAR SALVO NO BOTAO CADASTRAR
                
        		String email = txtEmail.getText();
                String senha = new String(txtSenha.getPassword());
                String rep = new String(txtRep.getPassword());

                if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                    throw new Exception("Preencha tudo!");
                }

                if (!senha.equals(rep)) {
                    throw new Exception("Senhas diferentes!");
                }
                if (senha.length() <4) {
                	throw new Exception("Senha inválida! Deve conter no minimo 4 caracteres.");
                }
                //CRIEI O 'SENHA.LENGTH', ELE SÓ IRÁ SALVAR AS SENHAS COM MAIS DE 4 CARACTERES. 
                //ASSIM DANDO UMA SEGURANÇA MAIOR.
               
               
                Cliente cliente = new Cliente(nome, email, senha);
                //AQUI ANTES ERA 'Cliente("Cliente", email, senha);
                //ASSIM TODO CLIENTE IRIA TER NOME DE CLIENTE, ENTAO MUDEI PARA 'NOME', ASSIM IRA PUXAR O NOME DO CLIENTE.
               
                Sistema.clienteLogado = cliente;

                ClienteDAO dao = new ClienteDAO();
                dao.cadastrar(cliente);
                
                JOptionPane.showMessageDialog(null, "Cadastro realizado!");

                new TelaMenu();
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        
        
        
        setVisible(true);
    
        
    }
}