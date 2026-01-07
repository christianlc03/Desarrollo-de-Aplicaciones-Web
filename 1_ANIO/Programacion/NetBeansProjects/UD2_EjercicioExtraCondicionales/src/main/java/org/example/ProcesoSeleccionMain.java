package org.example;

public class ProcesoSeleccionMain {
    public static void main(String[] args) {

        Persona p = new Persona();
        p.setNombre("Luisa");
        p.setAniosEnFront(3);
        p.setAniosEnBack(4);
        p.setSabeAngular(false);
        p.setSabeReact(true);
        p.setSabeSpring(true);
        p.setSabeLavarel(true);
        p.setCochePropio(false);
        p.setDisponibleViajes(true);

        if(p.getAniosEnFront()>=2 && (p.isSabeAngular() || p.isSabeReact())){
            System.out.println(p.getNombre() + " supera la primera fase");
            if ((p.getAniosEnBack()>2 && p.getAniosEnBack()<5)&&p.isSabeSpring()&&p.isSabeLavarel()){
                System.out.println(p.getNombre() + " supera la segunda fase");
                if (p.isCochePropio()||p.isDisponibleViajes()){
                    System.out.printf(p.getNombre() + " supera la tercera fase");
                }
                else {
                    System.out.println(p.getNombre() + " NO supera la tercera fase");
                }
            }
            else {
                System.out.println(p.getNombre() + " NO supera la segunda fase");
            }
        }
        else {
            System.out.println(p.getNombre() + " NO supera la primer fase");
        }
    }
}
