/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.u1.e13.pruebascanner;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaScanner {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dime tu nombre");
        String nombre = sc.nextLine();
        
        System.out.println("Dime tu primer apellido");
        String apellido1 = sc.nextLine();
        
        System.out.println("Dime un numero entero: ");
        int num1 = sc.nextInt();
        
        System.out.println("Dime otro numero entero: ");
        int num2 = sc.nextInt();
        
        System.out.println("Tu nombre es " + nombre + " y tu primer apellido es " + apellido1);
        
        int resSuma = num1 + num2;
        int resProducto = num1 * num2;
        
        System.out.println("Los números leídos son " + num1 + " y " + num2 + ". Y su suma es " + resSuma +  " y su producto es " + resProducto);
    }
}
