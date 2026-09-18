/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2ejercicio17;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class ProgramaCalculadora {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dime el primer numero");
        double num1 = sc.nextDouble();
        System.out.println("Dime el segundo numero");
        double num2 = sc.nextDouble();
        
        sc.nextLine();
        
        System.out.println("Dime que cuenta quieres que haga");
        String calculadora = sc.nextLine();
        
        switch(calculadora){
            case "+":
                //Se suma
                System.out.println("El resultado de " + num1 + " " + calculadora + " " + num2 + " es " + (num1 + num2));
                break;
            case "-":
                //Se resta
                System.out.println("El resultado de " + num1 + " " + calculadora + " " + num2 + " es " + (num1 - num2));
                break;
            case "*":
                //Se multiplican
                System.out.println("El resultado de " + num1 + " " + calculadora + " " + num2 + " es " + (num1 * num2));
                break;
            case "/":
                //Se divide
                System.out.println("El resultado de " + num1 + " " + calculadora + " " + num2 + " es " + (num1 / num2));
                break;
            default:
                //No se que cuenta quieres que haga
                break;
        }
    }
}
