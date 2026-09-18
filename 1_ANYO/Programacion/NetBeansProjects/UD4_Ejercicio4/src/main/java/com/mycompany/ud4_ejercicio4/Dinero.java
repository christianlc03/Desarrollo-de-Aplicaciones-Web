/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio4;

/**
 *
 * @author Usuario25
 */
public class Dinero {
    //VARIABLES
    private double cantidad;
    private Moneda moneda;
    
    //METODOS

    public Dinero(double cantidad, Moneda moneda) {
        if(cantidad < 0){
            System.out.println("Has introducido una cantidad negativa");
            cantidad = Math.abs(cantidad);
        }
        this.cantidad = cantidad;
        this.moneda = moneda;
    }

    public double getCantidad() {
        return cantidad;
    }

    public Moneda getMoneda() {
        return moneda;
    }
    
    public String toString(){
        String textoDevuelto;
        textoDevuelto = this.cantidad + moneda.getSimbolo();
        return textoDevuelto;
    }
}
