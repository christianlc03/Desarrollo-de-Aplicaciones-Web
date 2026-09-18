/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio7;

/**
 *
 * @author Usuario25
 */
public class Dispositivos {
    //VARIABLES
    
    private boolean encendido;
    private String marca, modelo;
    
    //METODOS

    public void encender(){
        this.encendido = true;
    }
    
    public void apagar(){
        this.encendido = false;
    }
    
    public boolean isEncendido() {
        return encendido;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    private int numOperTexto, numOperEntero;

    public void muestra(int elem) {
        numOperEntero++;
        System.out.println(elem);
    }

    public void muestra(String texto) {
        numOperTexto++;
        System.out.println(texto);
    }

    @Override
    public String toString() {
        return "Dispositivo{" + "marca=" + this.marca + ", modelo=" + this.modelo + ", encendido=" + this.encendido + '}';
    }

    
    
    
}
