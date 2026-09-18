/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Ejercicio1;

/**
 *
 * @author Usuario25
 */
public class Ordenador {
    private String marca, modelo;
    private int anioFabricacion;
    private boolean encendido;

    public Ordenador(){}
    
    public Ordenador(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }
    
    public Ordenador(String marca, String modelo, int anioFabricacion) {
        assert (anioFabricacion < 1990) : "No puede ser menor a 1990";
        assert marca!=null && !marca.equals("") : "No puede estar vacio";
        assert modelo!= null && !modelo.equals("") : "No puede estar vacio";
        
        this.marca = marca;
        this.modelo = modelo;
        this.anioFabricacion = anioFabricacion;
    }

    public void imprimeEstado(){
        System.out.println("---------------------");
        System.out.println("Estado del ordenador: ");
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Año de fabricacion: " + this.anioFabricacion);
        System.out.println("Encendido: " + this.encendido);
    }
    
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        assert marca!=null && !marca.equals("") : "No puede estar vacio";
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        assert modelo!= null && !modelo.equals("") : "No puede estar vacio";
        this.modelo = modelo;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        assert (anioFabricacion < 1990) : "No puede ser menor a 1990";
        this.anioFabricacion = anioFabricacion;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }
    
    
}
