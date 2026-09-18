/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pruebavg;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaVG
{

    public static void main(String[] args) {
        //Runners run = new Runners();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Introduce tu peso en kg");
        double peso = sc.nextDouble();
        System.out.println("Introduce tu estatura en metros");
        double altura = sc.nextDouble();
        
        double imc = peso / (altura * altura);
        System.out.println("Tu IMC es de " + imc);
        //run.StartRace();
    }
}
