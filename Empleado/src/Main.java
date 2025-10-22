public class Main {
    public static void main(String[] args) {
    Empleado empleado1 = new Empleado("Carlos", "Piedra Monge", "Gerente", 9.5, 2000);
    EmpleadoRH empleadoRH = new EmpleadoRH("Shelley", "Von Sweet", "Recepcionista", 8, 2500);

    empleadoRH.trabajar();
    empleadoRH.calcularSalario();

    empleado1.trabajar();
    empleado1.calcularSalario();
    }
}