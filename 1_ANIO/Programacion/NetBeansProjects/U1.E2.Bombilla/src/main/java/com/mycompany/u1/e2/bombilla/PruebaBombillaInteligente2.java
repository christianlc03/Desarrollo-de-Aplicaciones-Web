package com.mycompany.u1.e2.bombilla;

public class PruebaBombillaInteligente2 {
    public static void main(String[] args) {
        
        Bombilla_Inteligente b1 = new Bombilla_Inteligente();
        Bombilla_Inteligente b2 = new Bombilla_Inteligente();
        
        b1.encender();
        b1.apagar();
        b1.apagar();
        b1.apagar();
        
        b2.apagar();
        
        int NumVecesEncendida1 = b1.obtieneNumVecesEncendida();
        int NumVecesEncendida2 = b2.obtieneNumVecesEncendida();
        
        System.out.println("Bombilla 1 : " + NumVecesEncendida1);
        System.out.println("Bombilla 2 : " + NumVecesEncendida2);
    }
}
