/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio1;

/**
 *
 * @author Usuario25
 */
public class Persona {
    
    //VARIABLES
    
    private String nombre;
    private String dni;
    private Vehiculo cocheEnPropiedad;
    
    //METODOS
    
    public Persona(){
        
    }
    
    public Persona(String nombre, String dni){
        this.nombre = nombre;
        this.dni = dni;
    }
    
    public void comprarCoche(Vehiculo cocheComprado){
        this.cocheEnPropiedad = cocheComprado; 
    }
    
    public void venderCoche(){
        if(this.cocheEnPropiedad!= null){
            this.cocheEnPropiedad = null;
        }else{
            System.out.println("Error: la persona no tiene coche");
        }
    }
    
    public void arrancarCoche(){
        if(this.cocheEnPropiedad==null){
            System.out.println("Error: la persona no tiene coche");
        }else{
            cocheEnPropiedad.arrancar();
        }
    }
    
    public void apagarCoche(){
        if(this.cocheEnPropiedad!=null){
            cocheEnPropiedad.apagar();
        }else{
            System.out.println("Error: la persona no tiene coche");
        }
    }
    
    public void recorrerDistancia(double numKm){
        if(this.cocheEnPropiedad!=null){
            cocheEnPropiedad.recorrerDistancia(numKm);
        }else{
            System.out.println("Error: la persona no tiene coche");
        }
    }
    
    public void reponerCombustible(double numLitros){
        if(this.cocheEnPropiedad!=null){
            cocheEnPropiedad.reponerCombustible(numLitros);
        }else{
            System.out.println("Error: la persona no tiene coche");
        }
    }
}
