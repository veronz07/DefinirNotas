/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.ejercicio2;

import javax.swing.JOptionPane;
import Notas.NotasFinales;

/**
 *
 * @author Vero
 */
public class Ejercicio2 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        int cantidadNotas = 5;
        
        NotasFinales mostrar= new NotasFinales(cantidadNotas);
        mostrar.agregarNotas();
        
    }
}
