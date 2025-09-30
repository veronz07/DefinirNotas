/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Notas;

import javax.swing.JOptionPane;

/**
 *
 * @author Vero
 */
public class NotasFinales {
    private int cantidadNotas;

    public NotasFinales(int cantidadNotas) {
        this.cantidadNotas = cantidadNotas;
    }
    

    
    public void agregarNotas(){
        
        double notas[] = new double[cantidadNotas];
        int contador = 0;
        for (int i =0 ; i < notas.length ; i++){
            double nota= Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota #"+(i+1)+":"));
            notas[i]= nota ;
            if (nota >=3.0){
                contador++;
            }   
        }JOptionPane.showMessageDialog(null,"La cantidad de notas que son mayores o iguales que 3.0 son:"+ contador );
        
    }
        
    }

    

