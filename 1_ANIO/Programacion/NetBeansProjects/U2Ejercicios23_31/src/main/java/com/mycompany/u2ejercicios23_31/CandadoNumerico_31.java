/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u2ejercicios23_31;

/**
 *
 * @author chris
 */
public class CandadoNumerico_31 {
    public int numSecreto;
    
    public void setNumSecreto(int nuevoNumSecreto){
        numSecreto = nuevoNumSecreto;
    }
    
    public boolean seAbreCon(int numero){
        boolean abierto;
        if (numero == numSecreto){
            abierto = true;
        }
        else{
            abierto = false;
        }
        return abierto;
    }
}
