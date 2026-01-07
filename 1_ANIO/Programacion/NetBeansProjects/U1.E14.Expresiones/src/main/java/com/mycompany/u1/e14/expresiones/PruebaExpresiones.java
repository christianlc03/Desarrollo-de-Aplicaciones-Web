/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u1.e14.expresiones;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaExpresiones {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dame el numero a");
        double a = sc.nextInt();
        
        System.out.println("Dame el numero b");
        double b = sc.nextInt();
        
        System.out.println("Dame el numero c");
        double c = sc.nextInt();
        
        System.out.println("Dame el numero d");
        double d = sc.nextInt();
        
        double primerCalculo = (a + (b*38))/(c*d);
        double segundoCalculo = a + ((30-b)/(c+d));
        double tercerCalculo = b*a*((a+b)/(b/d));
        double cuartoCalculo = ((a+50)/b)  /  (c/(4+d));
        
        System.out.println("El primer calculo es " + primerCalculo);
        System.out.println("El segundo calculo es " + segundoCalculo);
        System.out.println("El tercer calculo es " + tercerCalculo);
        System.out.println("El cuarto calculo es " + cuartoCalculo);
    }
}
