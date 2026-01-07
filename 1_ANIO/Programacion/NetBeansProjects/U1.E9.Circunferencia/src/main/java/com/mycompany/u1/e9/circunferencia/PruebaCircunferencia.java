package com.mycompany.u1.e9.circunferencia;

public class PruebaCircunferencia {
    public static void main(String[] args) {
        
        Circunferencia cir = new Circunferencia();
        
        cir.estableceRadio(3);
        double perimetro = cir.calculaPerimetro();
        //double superficie = cir.calculaSuperficie();
        
        System.out.println("Perimetro : " + perimetro);
        System.out.println("Superficie : " + cir.calculaSuperficie());
    }
}
