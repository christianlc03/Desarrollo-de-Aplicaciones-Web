package com.mycompany.u1.e2.bombilla;

public class Bombilla {
    
    //VARIABLES
    public String marca;
    public int potencia;
    public boolean encendida;
    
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
    }
    
    public void apagar(){
        encendida = false;
    }
    
    public void imprimeEstado(){
        System.out.println(encendida);
    }
}
