/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2ejercicio19;

/**
 *
 * @author Usuario25
 */
public class errores {

    public static void main(String[] args) {
        double precio = 120;
        double descuento10 = 10.0;
        if (precio > 100) {
            precio = precio * descuento10;
        }
        System.out.println("Descuento del 10%: " + descuento10);
    }
}
