package view;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;

public class TelaLocalidade extends JFrame {

    public TelaLocalidade() {
    	getContentPane().setBackground(new Color(0, 0, 255));

        setTitle("FreshCutApp");
        setSize(500, 300);
        getContentPane().setLayout(null);

        JLabel lblLocal = new JLabel("Localidade: Rua Boqueirão do Leão, 777");
        lblLocal.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblLocal.setBounds(109, 86, 300, 30);
        getContentPane().add(lblLocal);
        
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	new TelaMenu();
        	dispose();
        	
        	}
        	
        });
        btnVoltar.setBounds(20, 227, 89, 23);
        getContentPane().add(btnVoltar);

        setVisible(true);
    }
}