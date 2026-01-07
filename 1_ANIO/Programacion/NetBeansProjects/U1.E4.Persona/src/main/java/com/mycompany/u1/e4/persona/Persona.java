package com.mycompany.u1.e4.persona;

public class Persona {
    
    //VARIABLES
    
    public String nombre;
    public int edad;
    public boolean trabaja;
    public boolean casada;
    
    //METODOS
    
    public void cambiaNombre(String nuevoNombre){
        nombre = nuevoNombre;
    }
    
    public void imprimeNombre(){
        System.out.println("El nombre es " + nombre);
    }
    
    public void cambiaEdad(int nuevaEdad){
        edad = nuevaEdad;
    }
    
    public void imprimeEdad(){
        System.out.println("Tiene " + edad + " años.");
    }
    
    public void consigueTrabajo(){
        trabaja = true;
    }
    
    public void pierdeTrabajo(){
        trabaja = false;
    }
    
    public void imprimeEstadoTrabajo(){
        if (trabaja == true){
            System.out.println("Esta trabajando");
        }
        else if(trabaja == false){
            System.out.println("No esta trabajando");
        }
    }
    
    public void seCasa(){
        casada = true;
    }
    
    public void seDivorcia(){
        casada = false;
    }
    
    public void imprimeEstadoCivil(){
        if (casada == true){
            System.out.println("Esta casada");
        }
        else if(casada == false){
            System.out.println("No esta casada");
        }
    }
    
    public void cumpleAnios(){
        edad++;
    }
    
    public int obtieneNumAnios(){
        return edad;
    }
}
