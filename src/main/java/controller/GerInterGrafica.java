/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author fsmar
 */
public class GerInterGrafica {
    
    private static GerInterGrafica myInstance = new GerInterGrafica();
    
    private GerenciadorDominio gerDominio;
    
    private GerInterGrafica() {
        try {
            gerDominio = new GerenciadorDominio();
        } catch (ClassNotFoundException | SQLException ex) {
            JOptionPane.showMessageDialog(null, ex,  "Inicialização", JOptionPane.ERROR_MESSAGE);
            System.exit(-1);
        }
    }
    
    public static GerInterGrafica getMyInstace() {
        return myInstance;
    }

    public GerenciadorDominio getGerDominio() {
        return gerDominio;
    }
    
}
