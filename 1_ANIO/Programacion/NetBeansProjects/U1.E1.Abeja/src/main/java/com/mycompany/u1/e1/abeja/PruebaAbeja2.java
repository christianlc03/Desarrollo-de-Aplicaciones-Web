package com.mycompany.u1.e1.abeja;

public class PruebaAbeja2 {

    public static void main(String[] args) {
        Abeja ab = new Abeja();
        
        ab.vuela();
        ab.cambiaPosicionX(2);
        ab.cambiaPosicionY(0);
        ab.sePosa();
        ab.cambiaCargaNectar(1);
        
        ab.vuela();
        ab.cambiaPosicionX(2);
        ab.cambiaPosicionY(2);
        ab.sePosa();
        ab.cambiaCargaNectar(2);
        
        ab.vuela();
        ab.cambiaPosicionX(0);
        ab.cambiaPosicionY(2);
        ab.sePosa();
        ab.cambiaCargaNectar(3);
        
        ab.imprimeEstadoVuelo();
        ab.imprimeNumCargasNectar();
        ab.imprimePeso();
        ab.imprimePosicionX();
        ab.imprimePosicionY();
    }
}
