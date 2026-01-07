/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejerciciomamiferopresentacion;

/**
 *
 * @author Usuario25
 */
public class Mamifero {
    //VARIABLES
    
    protected double peso;
    protected String alimentacion;
    
    //METODOS
    
    public void nace(){
        System.out.println("Hello World");
    }
    
    public void crece(){
        System.out.println("Me hago mayor");
    }
    
    public void reproduce(Mamifero m){
        System.out.println("Me reproduzco con " + m);
    }
    
    public void muere(){
        System.out.println("Me voy a matar");
    }
}
