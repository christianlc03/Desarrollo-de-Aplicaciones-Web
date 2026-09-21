package laboral;

import laboral.exception.DatosNoCorrectosException;

public class Empleado extends Persona{

    private int categoria;
    public int anyos;

    public Empleado(String nombre, String dni, char sexo, int categoria, int anyos) throws DatosNoCorrectosException {
        super(nombre, dni, sexo);
//        if(!(categoria >= 1 || categoria <= 10)){
//            //Lanzar excepcion
//            throw new DatosNoCorrectosException("Datos no correctos");
//        }
//        if(!(anyos >= 0)){
//            //Lanzar excepcion
//            throw new DatosNoCorrectosException("Datos no correctos");
//        }
        if(categoria < 1 || categoria > 10 || anyos < 0){
            throw new DatosNoCorrectosException("---- Datos no correctos ----");
        }
        this.categoria = categoria;
        this.anyos = anyos;
    }

    public Empleado(String nombre, String dni, char sexo) {
        super(nombre, dni, sexo);
        this.categoria = 1;
        this.anyos = 0;
    }

    public void setCategoria(int categoria){
        this.categoria = categoria;
    }

    public int getCategoria(){
        return this.categoria;
    }

    public void incrAnyo(){
        this.anyos++;
    }

    public void Imprime(){
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "categoria=" + categoria +
                ", anyos=" + anyos +
                ", nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", sexo=" + sexo +
                '}';
    }

    private void validaEmpleado(int categoria, int anyos){

    }
}
