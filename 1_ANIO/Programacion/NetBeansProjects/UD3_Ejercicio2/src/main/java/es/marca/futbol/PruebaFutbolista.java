/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.marca.futbol;

import es.marca.futbol.jugadores.Futbolista;

/**
 *
 * @author Usuario25
 */
public class PruebaFutbolista {
    public static void main(String[] args) {
        Futbolista f = new Futbolista("David","Caraballo");
        f.setLesionado(false);
        f.setSalario(2000);
        f.setNumGoles(20);
        f.marcaGol();
        f.marcaGol(30);
        f.golAnulado(31);
        f.golAnulado();
        f.setLesionado(true);
        f.marcaGol();
        System.out.println("Nombre : " + f.getNombre());
        System.out.println("Apellidos : " + f.getApellidos());
        System.out.println("NumGoles : " + f.getNumGoles());
        System.out.println("Salario : " + f.getSalario());
        System.out.println("Lesionado : " + f.isLesionado());
        
    }
}
