/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciou214;

import java.util.Scanner;

/**
 *
 * @author Usuario25
 */
public class PruebaEdades {
    public static void main(String[] args) {
        Persona p = new Persona();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Dime tu edad");
        p.setEdad(sc.nextInt());
        
        System.out.println("Dime tu nombre");
        p.setNombre(sc.nextLine());
        
        if (p.getEdad()>=0 && p.getEdad()<=3){
            System.out.println("Es un bebe");
        }
        else if (p.getEdad()>=4 && p.getEdad()<=12){
            System.out.println("Es un niño");
        }
        else if (p.getEdad()>=12 && p.getEdad()<=20){
            System.out.println("Es un adolescente");
        }
        else if (p.getEdad()>= 21){
            System.out.println("Es un adulto");
        }
    }
}
