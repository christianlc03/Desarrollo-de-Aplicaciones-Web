package com.mycompany.u1.e5.vehiculo;

public class PruebaVehiculo {

    public static void main(String[] args) {
        System.out.println("----- PRIMER VEHICULO -----");       
        Vehiculo v1 = new Vehiculo();
        
        v1.setNumRuedas(4);
        v1.setPotencia(100);
        v1.setConsumoPorKm(0.06);
        v1.reponerCombustible(30);
        
        v1.arrancar();
        v1.recorrerDistancia(100);
        v1.apagar();
        
        v1.arrancar();
        v1.recorrerDistancia(200);
        v1.apagar();
        
        v1.imprimeAutonomiaEnKm();
        v1.imprimeKmRecorridos();
        v1.imprimeLitrosEnDeposito();
        v1.imprimeNumRuedas();
        v1.imprimePotencia();
        
        
        System.out.println("----- SEGUNDO VEHICULO -----");
        Vehiculo v2 = new Vehiculo();
        
        v2.setNumRuedas(2);
        v2.setPotencia(80);
        v2.setConsumoPorKm(0.02);
        
        v2.reponerCombustible(20);
        v2.arrancar();
        v2.recorrerDistancia(220);
        v2.apagar();
        
        
        
        v2.arrancar();
        v2.recorrerDistancia(120);
        
        v2.imprimeAutonomiaEnKm();
        v2.imprimeKmRecorridos();
        v2.imprimeLitrosEnDeposito();
        v2.imprimeNumRuedas();
        v2.imprimePotencia();
    }
}
