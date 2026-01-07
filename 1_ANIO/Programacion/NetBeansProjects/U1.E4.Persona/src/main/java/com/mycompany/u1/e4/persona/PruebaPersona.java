package com.mycompany.u1.e4.persona;

public class PruebaPersona {

    public static void main(String[] args) {
        
        Persona p1 = new Persona();
        Persona p2 = new Persona();
        
        p1.cambiaNombre("Carmen");
        p1.cambiaEdad(15);
        
        p2.cambiaNombre("Alberto");
        p2.cambiaEdad(16);
        
        System.out.println("----------------");
        p1.imprimeNombre();
        p1.imprimeEdad();
        p1.imprimeEstadoTrabajo();
        p1.imprimeEstadoCivil();
        
        System.out.println("----------------");
        p2.imprimeNombre();
        p2.imprimeEdad();
        p2.imprimeEstadoTrabajo();
        p2.imprimeEstadoCivil();
        
        p1.cumpleAnios();
        p1.cumpleAnios();
        p1.cumpleAnios();
        p1.cumpleAnios();
        
        p2.cumpleAnios();
        p2.cumpleAnios();
        p2.cumpleAnios();
        
        var edad1 = p1.obtieneNumAnios();
        int edad2 = p2.obtieneNumAnios();
        
        System.out.println("----------------");
        System.out.println(p1.nombre + " tiene " + edad1 + " años.");
        System.out.println(p2.nombre + " tiene " + edad2 + " años.");
        
    }
}

