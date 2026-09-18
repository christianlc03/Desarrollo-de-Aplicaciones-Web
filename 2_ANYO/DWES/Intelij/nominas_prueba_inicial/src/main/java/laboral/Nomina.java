package laboral;

public class Nomina {

    private static final int SUELDO_BASE[] = {50000, 70000, 90000, 110000, 130000,
            150000, 170000, 190000, 210000, 230000};

    public float sueldo(Empleado emp){
        float sueldo = 0f;
        sueldo = SUELDO_BASE[emp.getCategoria()-1] + 5000 * emp.anyos;
        return sueldo;
    }



}
