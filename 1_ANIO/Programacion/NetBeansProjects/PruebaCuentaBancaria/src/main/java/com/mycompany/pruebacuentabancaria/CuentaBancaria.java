/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebacuentabancaria;

/**
 *
 * @author Usuario25
 */
public class CuentaBancaria {
    public String titular;
    public double saldo,interesAnual,comisionMantenimientoAnual;
    public int numMovimientos;
    
    public void estableceTitular(String t){
        titular = t;
        
    }
    public void estableceInteresAnual(double i){
     interesAnual = i;
    }
    
    public void estableceComisionMantenimientoAnual(double c){
        comisionMantenimientoAnual = c;
    }
    
    public void imprimeDatosCuenta(){
        System.out.println("Titular: "+titular);
        System.out.println("El saldo actual es de: "+saldo);
        System.out.println("Interes Anual: "+interesAnual);
        System.out.println("La comision mantenimiento Anual es: "+comisionMantenimientoAnual);
        System.out.println("El numero de moviimietnos son: "+numMovimientos);
    }
    
    public void depositar(double cantidad){
        saldo = saldo + cantidad;
        numMovimientos = numMovimientos + 1;
    }
    public void retirar(double cantidad){
        saldo = saldo - cantidad;
        numMovimientos = numMovimientos + 1;
    }
    
    public double calcularInteresMensual(){
        double interesMensual;
        interesMensual = (interesAnual /12);
        return interesMensual; 
        
    }
    
    public double  aplicarInteresMensual(){
        double interesMensuales=(interesAnual/12);
        saldo = saldo - interesMensuales;
        return saldo;
        
         
    }
    public double aplicarComisionMensual(){
        saldo = saldo - (comisionMantenimientoAnual/12);
        return saldo;
    }
    
}
    

