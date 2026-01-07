/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.personacondicional;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaPersonaCondicional {
    
    public static void main(String[] args) {
        
        PersonaCondicional pc = new PersonaCondicional();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dame la edad");
        int edad = sc.nextInt();
        pc.setEdad(edad);
        
        System.out.println("Dame la altura");
        int altura = sc.nextInt();
        pc.setAltura(altura);
        
        System.out.println("Dime si esta casado. True/False22");
        boolean casado = sc.nextBoolean();
        pc.setCasado(casado);
        
        
        if (pc.getEdad() >= 18){
            System.out.println("Ya eres un señor/a");
        }
        
        if (pc.getAltura() >= 185){
            System.out.println("Eres alto/a");
        }
        
        if (pc.isCasado() == false){
            System.out.println("No esta casado");
        }
    }
}
