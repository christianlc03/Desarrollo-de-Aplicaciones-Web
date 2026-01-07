package com.mycompany.cafeterias;

public class EquipoBaristas {

    private String nombre;
    private EquipoBaristas[] equipo;

    public EquipoBaristas(String nombreEquipo, Barista b1, Barista b2, Barista b3, Barista b4) {
        assert nombre != null : "El nombre no puede ser nulo o estar vacío";
        assert b1 != null : "El trabajador b1 no puede ser nulo o estar vacío";
        assert b2 != null : "El trabajador b2 no puede ser nulo o estar vacío";
        assert b3 != null : "El trabajador b3 no puede ser nulo o estar vacío";
        assert b4 != null : "El trabajador b4 no puede ser nulo o estar vacío";

        this.nombre = nombreEquipo;
        this.equipo = new EquipoBaristas[4];
        this.equipo = b1[0];
        this.equipo = b2[1];
        this.equipo = b3[2];
        this.equipo = b4[3];

        b1.setJefeTurno(true);
    }

    public String getNombre(String nombreEquipo) {
        for (EquipoBaristas eb : equipo) {
        }
        return nombreEquipo;
    }

    public double getCosteMensual() {
        double total = 0;
        for (EquipoBaristas eb : equipo) {
            total += eb.getCosteMensual();
        }
        return total;
    }

    public void getJefeTurno() {
        return b1.isJefeTurno();
    }

    public void getInfoEquipo() {
        System.out.println("Equipo Centro 1: " + b1.setNombre() + " " + b1.setApellidos()+"(jefe), "+b2.setNombre() + " " + b2.setApellidos() +", "+ b3.setNombre()+ " "+ b3.setApellido() + ", "+ b4.setNombre() + b4.setApellido());
    }
    
    public void cambiaJefeTurno(){
        for (int i = 1; i < equipo.length; i++) {
            
        }
    }

}
