/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio3;

/**
 *
 * @author Usuario25
 */
public class Venta {
    //VARIABLES
    private String fecha;
    private double importe;
    private Cliente cli;
    private Coche car;
    
    //METODOS

    public Venta(String fecha, double importe, Cliente cli, Coche car) {
        this.fecha = fecha;
        this.importe = importe;
        this.cli = cli;
        this.car = car;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public Cliente getCli() {
        return cli;
    }

    public void setCli(Cliente cli) {
        this.cli = cli;
    }

    public Coche getCar() {
        return car;
    }

    public void setCar(Coche car) {
        this.car = car;
    }
    
}
