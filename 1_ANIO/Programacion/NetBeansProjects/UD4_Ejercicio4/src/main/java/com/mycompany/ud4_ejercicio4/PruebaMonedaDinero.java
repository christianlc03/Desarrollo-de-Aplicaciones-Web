/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio4;

/**
 *
 * @author Usuario25
 */
public class PruebaMonedaDinero {
    public static void main(String[] args) {
        Moneda euro = new Moneda("Euro","€");
        Moneda dolar = new Moneda("Dolar","$");

        Dinero d1 = new Dinero(300.50, euro);
        Dinero d2 = new Dinero(-128.99, dolar);

        System.out.println("Precio: " + d1.toString());
        System.out.println("Precio: " + d2.toString());
        
        Moneda francosSuizos = new Moneda("Franco Suizo","Fr");
        Dinero d3 = new Dinero(12.78, francosSuizos);
        System.out.println("Precio: " + d3.toString());
    }
}
