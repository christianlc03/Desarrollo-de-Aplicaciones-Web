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
public class ParesDescendientes_28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        
        do{
            System.out.println("Numero comprendido entre 0 y 100");
            numero = sc.nextInt();
            if(!(numero >= 0 && numero <= 100)){
                System.out.println("El numero no esta entre 0 y 100");
            }
        }while(!(numero >= 0 && numero <= 100));
        
        System.out.println("---------");
        
        if (!(numero%2==0)){
            numero --;
        }
        
        while(numero >= 0){
            
            System.out.println(numero);
            numero = numero -2;
            
        }
    }
}
