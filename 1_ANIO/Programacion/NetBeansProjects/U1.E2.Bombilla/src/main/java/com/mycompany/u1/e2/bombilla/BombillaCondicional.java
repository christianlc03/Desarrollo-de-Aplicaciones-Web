/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u1.e2.bombilla;

/**
 *
 * @author Usuario25
 */
public class BombillaCondicional {
    
    //VARIABLES
    public String marca;
    public int potencia, numVecesEncendida;
    public boolean encendida, fundida;
    
    //METODOS
    public void setMarca(String nuevaMarca){
        marca = nuevaMarca;
    }
    
    public void imprimeMarca(){
        System.out.println(marca);
    }
    
    public void setPotencia(int nuevaPotencia){
        potencia = nuevaPotencia;
    }
    
    public void imprimePotencia(){
        System.out.println(potencia);
    }
    
    public void encender(){
//        if (encendida){
//            System.out.println("La bombilla ya estaba encendida");
//        }
//        else {
//            encendida = true;  
//            numVecesEncendida++;
//        } 
        if (fundida){
            System.out.println("La bombila esta fundida y no se puede encender");
        }
        else{
            numVecesEncendida++;
            if (numVecesEncendida == 10){
                fundida = true;
            }
            else if (numVecesEncendida < 10){
                if (encendida){
                    System.out.println("La bombilla ya estaba encendida");
                }
                else{
                    encendida = true;
                }
            }
        }
        
    }
    
    public void apagar(){
//        if (!encendida){
//            System.out.println("La bombilla ya estaba apagada");
//        }
//        else{
//            encendida = false;
//        }
        if (fundida){
            System.out.println("La bombilla esta fundida y no se puede apagar");
        }
        else if (!encendida){
            System.out.println("La bombilla ya estaba apagada");
        }
        else{
            encendida = false;
        }
        
    }
    
    public void imprimeEstado(){
        if (fundida){
            System.out.println("La bombilla esta fundida");
        }
        else{
            System.out.println("La bombilla esta: " + encendida);
        } 
    }
    
    public int getNumVecesEncendida(){
        int getNumVecesEncendida = numVecesEncendida;
        return getNumVecesEncendida;
    }
}
