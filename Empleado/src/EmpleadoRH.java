public class EmpleadoRH extends Empleado {

    //Constructores
    public EmpleadoRH(String nombre, String apellidos, String puesto, double horasTrabajadasXDia, double pagoXHora) {
        super(nombre, apellidos, puesto, horasTrabajadasXDia, pagoXHora);
    }

    //Funcionalidad
    public void contratarEmpleado(String nombre, String apellidos, String puesto, byte horasTrabajadasXDia, double pagoXHora) {
        Empleado empleado = new Empleado(nombre, apellidos, puesto, horasTrabajadasXDia, pagoXHora);
    }
}
