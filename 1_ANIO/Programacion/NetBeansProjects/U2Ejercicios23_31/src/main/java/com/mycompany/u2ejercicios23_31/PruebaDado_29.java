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
public class PruebaDado_29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dado_29 d = new Dado_29();
        int numero; 
        int tiradaDado = 0;
        do{
            System.out.println("Que numero saldra entre 1 y 6");
            numero = sc.nextInt();
            if(!(numero >= 1 && numero <= 6)){
                System.out.println("Error: Numero no valido");
            }
        }while(!(numero >= 1 && numero <= 6));
        
        while(!(tiradaDado == numero)){
            tiradaDado = d.tirada();
            System.out.println("He tirado otra vez");
        }
    }
}
