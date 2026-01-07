/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.u2ejercicio19;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaValidaEntrda {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Scanner scText = new Scanner(System.in);
    int mayorCero;
    int menorIgualCero;
    double realRango;
    String siNo;

    do{
        System.out.println("Dame un numero que sea mayor estricto que cero");
        mayorCero = sc.nextInt();  
        //REÑIRLE
        if (!(mayorCero > 0)){
            System.out.println("Te has equivocado, te pedimos un numero mayor estricto que cero");
        }
    }while(!(mayorCero > 0));
     
    //Apartado 2
    do{
        System.out.println("Dame un numero entero que sea menor o igual que cero");
        menorIgualCero = sc.nextInt();
        
        if (!(menorIgualCero<=0)){
        System.out.println("El numero debe ser menor o igual que cero");
    }
    }while(!(menorIgualCero<=0));
     
    
    
    //Apartado 3
    do{
        System.out.println("Dame un numero real que este entre 1.3 y 19.8 ambos incluidos");
        realRango = sc.nextDouble();
        
        if (realRango < 1.3 || realRango > 19.8){
            System.out.println("El numero debe de estar comprendido entre 1.3 y 19.8");
        }
    }
    while(realRango < 1.3 || realRango > 19.8);
    
    //Apartado 4
    do{
        System.out.println("Dime si o no (formato S o N) :");
        siNo = scText.nextLine();
        
        //REÑIRLE
        if (!(siNo.equals("S") || siNo.equals("N"))){
            System.out.println("Te has equivocado, te pedimos S o N");
        }
    }while (!(siNo.equals("S") || siNo.equals("N")));
    
    
    }
}
