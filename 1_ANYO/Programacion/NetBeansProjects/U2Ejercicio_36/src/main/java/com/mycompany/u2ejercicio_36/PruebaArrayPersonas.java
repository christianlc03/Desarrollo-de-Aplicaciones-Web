/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2ejercicio_36;

/**
 *
 * @author Usuario25
 */
public class PruebaArrayPersonas {
    public static void main(String[] args) {
        Persona[] p = new Persona[4];
        
        for(int i=0; i<p.length;i++){
            p[i] = new Persona();
        }
             
//        p[0] = new Persona();
        
        p[0].setRol("padre");
        p[0].setEdad(43);
        
        // p[1] = new Persona();
        p[1].setRol("madre");
        p[1].setEdad(40);
        
        p[2].setRol("hijo");
        p[2].setEdad(24);
        
        p[3].setRol("hija");
        p[3].setEdad(14);
        
        System.out.println("La posicion 0 la ocupa el " + p[0].getRol() + " con " + p[0].getEdad() + " anios" );
        System.out.println("La posicion 1 la ocupa el " + p[1].getRol() + " con " + p[1].getEdad() + " anios" );
        System.out.println("La posicion 2 la ocupa el " + p[2].getRol() + " con " + p[2].getEdad() + " anios" );
        System.out.println("La posicion 3 la ocupa el " + p[3].getRol() + " con " + p[3].getEdad() + " anios" );
        
        System.out.println("-------------------");
        p[2] = null;
        
        System.out.println("-------------------");
        p[2] = new Persona();
        p[2].setRol("abuelo");
        p[2].setEdad(80);
        
        System.out.println("La posicion 2 la ocupa el " + p[2].getRol() + " con " + p[2].getEdad() + " anios" );
    }
 
}
