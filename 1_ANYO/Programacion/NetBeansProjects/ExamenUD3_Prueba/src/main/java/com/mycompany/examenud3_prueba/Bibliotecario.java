/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examenud3_prueba;

/**
 *
 * @author Usuario25
 */
public class Bibliotecario {
    //VARIABLES
    private String nombre, apellidos;
    private double sueldoMensual;
    private int edad;
    private boolean jefeSucursal;
    
    
    //METODOS

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        assert nombre!= null && !nombre.equals("") : "El nombre es nulo";
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        assert apellidos!= null && !apellidos.equals("") : "El apellido es nulo";
        this.apellidos = apellidos;
    }

    public double getSueldoMensual() {
        return sueldoMensual;
    }

    public void setSueldoMensual(double sueldoMensual) {
        assert sueldoMensual>1000.80 : "El sueldo es menor al SMI";
        this.sueldoMensual = sueldoMensual;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        assert edad>=18 : "Es menor de edad";
        this.edad = edad;
    }

    public boolean isJefe_sucursal() {
        return jefeSucursal;
    }

    public void setJefe_sucursal(boolean jefe_sucursal) {
        this.jefeSucursal = jefe_sucursal;
    }

    public Bibliotecario(String nombre, String apellidos, double sueldoMensual, int edad) {
        assert nombre!= null && !nombre.equals("") : "El nombre es nulo";
        assert apellidos!= null && !apellidos.equals("") : "El apellido es nulo";
        assert sueldoMensual>1000.80 : "El sueldo es menor al SMI";
        assert edad>=18 : "Es menor de edad";
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.sueldoMensual = sueldoMensual;
        this.edad = edad;
    }

    public Bibliotecario(String nombre, String apellidos, int edad) {
        assert nombre!= null : "El nombre es nulo";
        assert apellidos!= null : "El apellido es nulo";
        assert edad>=18 : "Es menor de edad";
        this.sueldoMensual = 1000.80;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
    }
    
    
    
}
