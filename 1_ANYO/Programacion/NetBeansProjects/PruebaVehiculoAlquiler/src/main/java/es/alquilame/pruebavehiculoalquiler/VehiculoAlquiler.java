/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.alquilame.pruebavehiculoalquiler;

/**
 *
 * @author chris
 */
public class VehiculoAlquiler {
    
    //VARIABLES
    
    public String matricula;
    public int numDiasAlquilerCliente;
    public int numTotalDiasAlquilado;
    public double precioDiario;
    public double kilometraje;
    
    //METODOS
    
    public void estableceMatricula(String nuevaMatricula){
        matricula = nuevaMatricula;
    }
    
    public void establecePrecioDiario(double nuevoPrecio){
        precioDiario = nuevoPrecio;
    }
    
    public void estableceKilometraje(double nuevoKilometraje){
        kilometraje = nuevoKilometraje;
    }
    
    public String obtieneMatricula(){
        return matricula;
    }
    
    public int obtieneNumDiasAlquilerCliente(){
        return numDiasAlquilerCliente;
    }
    
    public int obtieneNumTotalDiasAlquilado(){
        return numTotalDiasAlquilado;
    }
    
    public double obtienePrecioDiario(){
        return precioDiario;
    }
    
    public double obtieneKilometraje(){
        return kilometraje;
    }
    
    public void alquilaVehiculo(int numDias){
        numTotalDiasAlquilado = numTotalDiasAlquilado + numDias;
        numDiasAlquilerCliente = numDias;
    }
    
    public void devuelveVehiculo(double kmRecorridos){
        kilometraje += obtieneKilometraje();
        numDiasAlquilerCliente = 0;
    }
    
    public double calculaPrecioTotalAlquilerNormal(){
        return numDiasAlquilerCliente * precioDiario;
    }
    
    public double calculaPrecioTotalAlquilerSocios(){
        double PrecioTotal = numDiasAlquilerCliente * precioDiario;
        return PrecioTotal - (0.15 * PrecioTotal);
    }
    
    
}
