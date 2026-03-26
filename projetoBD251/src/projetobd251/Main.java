/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetobd251;

import javax.swing.SwingUtilities;

/**
 *
 * @author Alunos
 */
public class Main {
    public static void main(String[] args) {
        
        // carregar a tela splash 
        // metodo 1 chamada direta da tela splash 
        //new TelaSplash().setVisible(true);
        
        // metodo 2 recriando a tela splash e configurando
        SwingUtilities.invokeLater(() -> {
            TelaSplash TSplash = new TelaSplash();
            TSplash.setSize(300, 400);
            TSplash.setLocationRelativeTo(null);
            TSplash.setVisible(true);
        });
    }
}
