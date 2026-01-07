package com.mycompany.u1.e9.circunferencia;

public class Circunferencia {

    //VARIABLES
    
    public double radio;
    
    //METODOS
    
    public void estableceRadio(double nuevoRadio){
        radio = nuevoRadio;
    }
    
    public double calculaPerimetro(){
        double perimetro = Math.PI * radio;
        return perimetro;
    }
    
    public double calculaSuperficie(){
        double superficie = Math.PI * (radio * radio);
        return superficie;
    }
}
