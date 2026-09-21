package launcher;

import laboral.Empleado;
import laboral.Nomina;
import laboral.exception.DatosNoCorrectosException;

/**
 * @ Author
 */

public class CalculaNominas {

    /**
     *
     * @param args
     * @throws DatosNoCorrectosException
     */
    public static void main(String[] args){
        try {
            Empleado james = new Empleado("James Cosling", "32000032G", 'M', 4, 7);
            Empleado ada = new Empleado("Ada Lovelace", "32000031R", 'F');

            escribe(james, ada);

            ada.incrAnyo();

            james.setCategoria(9);

            System.out.println("-------------------");
            escribe(james, ada);

            Empleado matute = new Empleado("Antonio Matute Gago", "12345678A", 'F', 0, 1);
        }catch (DatosNoCorrectosException ex){
            System.out.println(ex.getMessage());
        }

    }

    private static void escribe(Empleado emp1, Empleado emp2){
        Nomina nomina = new Nomina();
        float sueldoEmp1 = nomina.sueldo(emp1);
        float sueldoEmp2 = nomina.sueldo(emp2);
        emp1.Imprime();
        System.out.println("Su sueldo es de " + sueldoEmp1 + "€ ");
        emp2.Imprime();
        System.out.println("Su sueldo es de " + sueldoEmp2 + "€ ");
    }

}
