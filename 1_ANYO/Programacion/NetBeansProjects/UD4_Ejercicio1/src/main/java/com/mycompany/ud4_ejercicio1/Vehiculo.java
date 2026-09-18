/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio1;

/**
 *
 * @author Usuario25
 */
public class Vehiculo {
   
    //VARIABLES
    
    public int numRuedas;
    public double potencia;
    public double litrosEnDeposito;
    public double consumoPorKm;
    public boolean arrancado;
    public double kmRecorridos;
    
    //METODOS
    
    
    
    public void setNumRuedas(int nuevoNumRuedas){
        numRuedas = nuevoNumRuedas;
    }
    
    public void setPotencia(double nuevaPotencia){
        potencia = nuevaPotencia;
    }
    
    public void setConsumoPorKm(double nuevoConsumoPorKm){
        consumoPorKm = nuevoConsumoPorKm;
    }
    
    public void reponerCombustible(double numLitrosRepuesto){
        litrosEnDeposito = litrosEnDeposito + numLitrosRepuesto;
    }
    
    public void recorrerDistancia(double numKm){
        double litrosGastado = consumoPorKm * numKm;
        litrosEnDeposito = litrosEnDeposito - litrosGastado;
        kmRecorridos = kmRecorridos + numKm;
    }
    
    public void arrancar(){
        arrancado = true;
    }
    
    public void apagar(){
        arrancado = false;
    }
    
    public void imprimeAutonomiaEnKm(){
        double AutonomiaKm = litrosEnDeposito / consumoPorKm;
        System.out.println("El vehiculo consume " + consumoPorKm + " litros/km, tiene " + litrosEnDeposito + " litros en el deposito, así que puede recorrer " + AutonomiaKm + " km");
    }
    
    public void imprimeNumRuedas(){
        System.out.println("El vehiculo tiene " + numRuedas + " ruedas");
    }
    
    public void imprimePotencia(){
        System.out.println("Tiene una potencia de " + potencia + " CV " );
    }
    
    public void imprimeLitrosEnDeposito(){
        System.out.println("Tiene en el deposito " + litrosEnDeposito + " litros");
    }
    
    public void imprimeKmRecorridos(){
        System.out.println("Lleva recorridos " + kmRecorridos + " km");
    }
}
