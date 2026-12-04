/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author Discentes
 */
public class ControladorFracao {
    JLabel jLabelTotal;
    JFormattedTextField jftf1, jftf2;

    public ControladorFracao(JLabel jLabelTotal, JFormattedTextField jftf1, JFormattedTextField jftf2) {
        this.jLabelTotal = jLabelTotal;
        this.jftf1 = jftf1;
        this.jftf2 = jftf2;
    }
    
    
    
    public void calcular(){
        int v1 = Integer.parseInt(jftf1.getText());
        int v2 = Integer.parseInt(jftf2.getText());
        if (v2 == 0){
            jLabelTotal.setText("Denominador inválido");
        } else {
            float t = (float) v1/v2;
            jLabelTotal.setText(String.format("%.2f", t));
        }
    }
    
}
