/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio7;

/**
 *
 * @author Usuario25
 */
public class Procesador extends Dispositivos{
    //VARIABLES
    
    private int numOperaciones;
    
    //METODOS
    
    public double sumar(int a, int b){
        numOperaciones++;
        return a + b;
    }
    
    public double restar(int a, int b){
        numOperaciones++;
        return a-b;
    }
    
    public double multiplicar(int a, int b){
        numOperaciones++;
        return a*b;
    }
    
    public double dividir(int a, int b){
        numOperaciones++;
        return a/b;
    }

    @Override
    public void encender() {
        super.encender();
        numOperaciones = 0;
    }

    @Override
    public String toString() {
        return super.toString() + ""; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
}
