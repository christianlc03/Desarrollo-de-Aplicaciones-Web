/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2ejercicios23_31;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaDibujoTriangulo_34 {
    public static void main(String[] args) {
        //VARIABLES
        int tamanio;
        int numeroLinea;
        int cantidadBola;
        
        //FUNCIONES
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("Dime el tamaño del triangulo (5-30)");
            tamanio = sc.nextInt();
            if (!(tamanio >= 5 && tamanio <= 30)){
                System.out.println("Error: Numero no valido");
            }
        }while(!(tamanio >= 5 && tamanio <= 30));
        
        
        for(numeroLinea = 1; numeroLinea <= tamanio; numeroLinea++){
            //System.out.print("*");          
            for (cantidadBola = 0; cantidadBola < numeroLinea; cantidadBola++){
                //System.out.println("");
                //PONE UNA BOLITA
                System.out.print("*");
            }
            //HACE EL  SATO DE LINEA
            System.out.println("");
        }
    }
}
