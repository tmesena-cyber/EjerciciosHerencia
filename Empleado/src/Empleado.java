public class Empleado {
    //Atributos
    protected String nombre;
    protected String apellidos;
    protected String puesto;
    public final double horasTrabajadasXDia;
    public final double pagoXHora;

    //Constructores
    public Empleado(String nombre, String apellidos, String puesto, double horasTrabajadasXDia, double pagoXHora) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
        this.horasTrabajadasXDia = horasTrabajadasXDia;
        this.pagoXHora = pagoXHora;
    }

    //Getters
    public String getNombre() {
        return nombre;
    }
    public String getApellidos() {
        return apellidos;
    }
    public double getHorasTrabajadasXDia() {
        return horasTrabajadasXDia;
    }
    public double getPagoXHora() {
        return pagoXHora;
    }
    public String getPuesto() {
        return puesto;
    }

    //Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    //ToString
    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", puesto='" + puesto + '\'' +
                '}';
    }

    //Equals
    public boolean equals(Empleado empleado){
        return nombre.equals(empleado.getNombre()) &&
                apellidos.equals(empleado.getApellidos());
    }

    //Funcionalidad
    public void trabajar(){
        System.out.println("El empleado comienza su labor.\n");
    }
    public void calcularSalario(){
        double salario = (getPagoXHora() * getHorasTrabajadasXDia()) * 28;
        System.out.println("El salario de " + getNombre() + getApellidos() + " es de ₡" + salario + "\n");
    }
}
