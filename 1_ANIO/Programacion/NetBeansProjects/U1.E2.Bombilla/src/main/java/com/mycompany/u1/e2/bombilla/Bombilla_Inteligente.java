package com.mycompany.u1.e2.bombilla;

public class Bombilla_Inteligente {
    
    //VARIABLES
    public String marca;
    public int potencia;
    public boolean encendida;
    public int numVecesEncendida;
    
    //METODOS
    
    public void cambiarMarca(String nuevaMarca){
        marca = nuevaMarca;
    }
    
    public void imprimeMarca(){
        System.out.println(marca);
    }
    
    public void cambiaPotencia(int nuevaPotencia){
        potencia = nuevaPotencia;
    }
    
    public void imprimePotencia(){
        System.out.println(potencia);
    }
    
    public void encender(){
        encendida = true;
        numVecesEncendida++;
    }
    
    public void apagar(){
        encendida = false;
    }
    
    public void imprimeEstado(){
        System.out.println(encendida);
    }
    
    public int obtieneNumVecesEncendida(){
        return numVecesEncendida;
    }
}