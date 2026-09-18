package com.mycompany.cafeterias;

public class Barista {
    private String nombre, apellidos;
    private double salario;
    private int edad;
    private boolean jefeTurno;
    private final double SALARIO_MIN = 1000.80;

    public Barista(String nombre, String apellidos, double salario, int edad) {
        assert nombre != null : "El nombre no puede ser nulo o estar vacío";
        assert apellidos != null : "El apellido no puede ser nulo o estar vacío";
        assert edad < 18 : "No puede ser menor de 18 años";
        assert salario != SALARIO_MIN : "No puede tener un salario menor que el salario minimo";
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.salario = salario;
        this.edad = edad;
    }

    public Barista(String nombre, String apellidos, int edad) {
        assert nombre != null : "El nombre no puede ser nulo o estar vacío";
        assert apellidos != null : "El apellido no puede ser nulo o estar vacío";
        assert edad < 18 : "No puede ser menor de 18 años";
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public boolean isJefeTurno() {
        return jefeTurno;
    }

    public void setJefeTurno(boolean jefeTurno) {
        this.jefeTurno = jefeTurno;
    }
    
    
}
