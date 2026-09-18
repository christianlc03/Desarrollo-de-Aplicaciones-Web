package com.mycompany.u1.e2.bombilla;

public class PruebaBombillaInteligente {
    public static void main(String[] args) {
        
        Bombilla_Inteligente boIn = new Bombilla_Inteligente();
       
        boIn.encender();
        boIn.apagar();
        boIn.encender();
        
        int numVecesEncendida = boIn.obtieneNumVecesEncendida();
        System.out.println(numVecesEncendida);
    }
}
