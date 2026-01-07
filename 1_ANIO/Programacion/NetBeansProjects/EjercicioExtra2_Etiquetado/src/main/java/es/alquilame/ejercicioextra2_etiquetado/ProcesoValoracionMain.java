/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.alquilame.ejercicioextra2_etiquetado;

/**
 *
 * @author chris
 */
public class ProcesoValoracionMain {
    public static void main(String[] args) {
        Persona p = new Persona();
        
        p.setNombre("Luisa");
        p.setAniosEnFront(3);
        p.setAniosEnBack(4);
        p.setSabeAngular(false);
        p.setSabeReact(true);
        p.setSabeSpring(true);
        p.setSabeLaravel(true);
        p.setCochePropio(false);
        p.setDisponibleViajes(true);
        
        if (p.getAniosEnFront()>=2 && (p.isSabeAngular() || p.isSabeReact())){
            System.out.println("#Front-end");
        }
        if(p.getAniosEnBack()>=2 && p.getAniosEnBack()<=5 && p.isSabeSpring() && p.isSabeLaravel()){
            System.out.println("#Back-end");
        }
        if(p.getAniosEnBack()<2 && p.getAniosEnFront()<2){
            System.out.println("#Junior");
        }
        if((p.getAniosEnBack()>=2 && p.getAniosEnBack()<=5) || (p.getAniosEnFront()>=2 && p.getAniosEnFront()<=5)){
            System.out.println("#Intermediate");
        }
        if(p.getAniosEnBack()>5 || p.getAniosEnFront()>5){
            System.out.println("#Senior");
        }
        if(p.isCochePropio() || p.isDisponibleViajes()){
            System.out.println("#Disponible");
        }
        else{
            System.out.println("#NoDisponible");
        }
    }
}
