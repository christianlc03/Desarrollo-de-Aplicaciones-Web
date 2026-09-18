/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2ejercicios23_31;

import java.util.Scanner;

/**
 *
 * @author chris
 */
public class RevientaCandado_31 {
    public static void main(String[] args) {
        CandadoNumerico_31 candado = new CandadoNumerico_31();
        Scanner sc = new Scanner(System.in);
        int numeroSecreto;
        
        //PIDE Y COMPRUEBA QUE ELNUMERO ESTE ENTRE 0 Y 9999
        do{
            //La genera el usuario
            /*
            System.out.println("Introduce un numero secreto entre 0 y 9999");
            numeroSecreto = sc.nextInt();
            candado.setNumSecreto(numeroSecreto);
            */
            numeroSecreto = (int)(Math.random()*10000 + 1);
            candado.setNumSecreto(numeroSecreto);
            if(!(numeroSecreto >= 0 && numeroSecreto <= 9999)){
                System.out.println("Error: Numero no valido");
            }
        }while(!(numeroSecreto >= 0 && numeroSecreto <= 9999));
        
        int pruebaNumero = 0;
        
        //MIENTRAS QUE seAbreCon DEVUELVA FALSE
        while(!(candado.seAbreCon(pruebaNumero))){
            candado.seAbreCon(pruebaNumero);
            System.out.println("Probando con el numero " + pruebaNumero + ": no se abre");
            pruebaNumero ++;
        }
        
        //SI seAbreCon DEVUELVE TRUE
        if (candado.seAbreCon(pruebaNumero)){
            System.out.println("Probando con el numero " + pruebaNumero + ": SE ABRE");
        }
    }
}
    
