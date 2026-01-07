/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio4;

/**
 *
 * @author Usuario25
 */
public class PruebaArticulo {
    public static void main(String[] args) {
        Moneda euro = new Moneda("Euro","€");
        
        Dinero din1 = new Dinero(30, euro);
        Articulo sony = new Articulo(1,"Auriculares SONY FW22",din1);
        
        Dinero din2 = new Dinero(50, euro);
        Articulo mehosy = new Articulo(2,"Teclado Mehosy RT302", din2);
        
        Dinero din3 = new Dinero(25, euro);
        Articulo delta = new Articulo(3,"Ratón Inalámbrico Delta 3", din3);
        
        System.out.println(sony.toString() + "\n" + mehosy.toString() + "\n" + delta.toString());
        
        sony.setPrecio(new Dinero(39, euro));
        
        System.out.println(sony.toString());
        
        mehosy.setPrecio(new Dinero(-50, euro));
        
        System.out.println(mehosy.toString());
        
        
        
        
    }
}
