/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio7;

/**
 *
 * @author Usuario25
 */
public class MemoriaRAM extends Dispositivos{
    //VARIABLES
    
    private final int TAM = 100;
    private int array[]  = new int[TAM];
    private int numOperLectura, numOperEscritura;
   
    //METODOS
    
    public void escribirPosicion(int pos, int dato){
        if(pos >= 0 && pos < TAM){
            array[pos] = dato;
            numOperEscritura++;
        }
        else{
            System.out.println("Error: posicion incorrecta");
        }
    }
    
    public int leerPosicion(int pos){
        if(pos >= 0 && pos < TAM){
            numOperLectura++;
            return array[pos];
        }
        else{
            System.out.println("Error: posicion incorrecta");
            return -1;
        }
    }
    
    @Override
    public void encender(){
        super.encender();
        numOperLectura = 0;
        numOperEscritura = 0;
        array = new int[TAM];
    }
}
