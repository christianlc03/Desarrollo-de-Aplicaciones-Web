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
public class PruebaCasting {
    
    public static void main(String[] args) {
        
        PersonaCondicional p = new PersonaCondicional();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dime tu edad");
        p.setEdad(sc.nextInt());
        
        System.out.println("Dime tu altura");
        p.setAltura(sc.nextInt());
        
        p.setCasado(false);
        
        if(p.getEdad() >= 18 && p.getEdad() <= 30 && p.isCasado() && p.getAltura() > 175){
            System.out.println("Has conseguido el papel");
        }
        
        if(p.getEdad() > 18 && p.getEdad() < 30 && p.isCasado()){
            System.out.println("Has conseguido el papel");
        }
        
        if (p.getEdad() > 30 && p.getEdad() < 40 &&  p.isCasado() && p.getAltura() > 190){
            System.out.println("Has conseguido el papel");
        }
        
        if(p.getEdad() >= 40 && !p.isCasado()){
            System.out.println("Has conseguido el papel");
        }
        
        //¿Cómo reescribirías el if del ejercicio anterior si la última condición fuera la siguiente?
        
        if (p.getEdad() >= 40 || !p.isCasado()){
            System.out.println("Has conseguido el papel");
        }
        
        //No, porque en el momento en el que una persona este casada ya la ultima condicion no la cumpliria en todos los if.
        
    }
}
