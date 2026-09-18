/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examenud3_prueba;

/**
 *
 * @author Usuario25
 */
public class SucursalBiblioteca {
    //VARIABLES
    private String nombre;
    Bibliotecario array[]= new Bibliotecario[3];
    
    //METODOS
    public SucursalBiblioteca (String nombre, Bibliotecario jefe, Bibliotecario bib1, Bibliotecario bib2){
        assert nombre!= null && !nombre.equals("") : "El nombre es nulo";
        assert jefe != null : "El jefe es nulo";
        assert bib1 != null : "El bibliotecario 1 es nulo";
        assert bib2 != null : "El bibliotecario 2 es nulo";
        array[0] = jefe;
        array[1] = bib1;
        array[2] = bib2;
    }
    
    public double getCostoMensual(){
        double CostoMensual=0;
        for (Bibliotecario item : array) {
            CostoMensual += item.getSueldoMensual();
        }
        return CostoMensual;
    }
    
    public int getEdadPromedio(){
        int edad = 0;
        for(Bibliotecario item: array){
            edad += item.getEdad();
        }
        int edadPromedio = edad/array.length;
        return edadPromedio;
    }
    
    public Bibliotecario getJefeSucursal(){
        return array[0];
    }
}
