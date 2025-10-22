public class Main {
    public static void main(String[] args) {
        CuentaAhorros miCuenta = new CuentaAhorros(500);
        Cuenta miOtraCuenta = new Cuenta(500);

        System.out.println("");
        miCuenta.retirar(400);
        miCuenta.retirar(1);
        miCuenta.depositar(200);
        miCuenta.retirar(1);

        System.out.println("");
        miOtraCuenta.retirar(500);
        miOtraCuenta.depositar(23);
    }
}