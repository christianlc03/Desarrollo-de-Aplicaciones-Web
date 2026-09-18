/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ud4_ejercicio2;

/**
 *
 * @author Usuario25
 */
public class PruebaClienteUsuario {

    public static void main(String[] args) {
        Cliente pepeClient = new Cliente("Pepe", "459483490I");
        
        Usuario pepeUser = new Usuario("pepeuser", "Hola1234", pepeClient);
        
        Usuario erroruser = new Usuario("erroruser","Hola567", null);
        
        System.out.println("Nombre: " + erroruser.getNombre() + ", contrasena: " + erroruser.getPassword());
        
        Cliente juan = new Cliente("Juan","45L");
        
        Usuario juanuser = new Usuario("juanuser","Hola891",juan);
        
        juan.setUsuario(juanuser);
        
        juan.getUsuario().setPassword("pepito");
        
        
        
    }
}
