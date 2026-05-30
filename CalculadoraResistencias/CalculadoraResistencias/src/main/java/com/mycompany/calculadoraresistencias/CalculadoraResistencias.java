/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadoraresistencias;
import PaqueteCalculadoraResistencias.Ventana;
/**
 *
 * @author ASUS
 */
public class CalculadoraResistencias {

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana().setVisible(true);
            }
        });
    }
}
