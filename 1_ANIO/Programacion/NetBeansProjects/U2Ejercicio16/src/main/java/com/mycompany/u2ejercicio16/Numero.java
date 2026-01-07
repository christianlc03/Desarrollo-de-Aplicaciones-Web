/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2ejercicio16;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class Numero { 
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dame un numero");
        double num = sc.nextDouble();
        
        System.out.println("MENU DE POTENCIAS");
        System.out.println("1-Calcular el cuadrado");
        System.out.println("2-Calcular el cubo");
        System.out.println("3-Calcular la raiz cuadrada");
        System.out.println("Escoja una opcion:");
        int opcion = sc.nextInt();
        
        switch(opcion){
            case 1:
                //Calcula el cuadrado
                System.out.println("El cuadro de " +  num + " es " + Math.pow(num, 2));
            break;
            
            case 2:
                //Calcula el cubo
                System.out.println("El cubo de " + num + " es " + Math.pow(num, 3));
            break;
            
            case 3:
                //Calcula la raiz cuadrada
                System.out.println("La raiz cuadra de " + num + " es " + Math.pow(num, 1/2));
            break;
            
            default:
                //Defecto
                System.out.println("Opción incorrecta");
            break;
        }
    }
}
