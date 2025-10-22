public class CuentaAhorros extends Cuenta{

    //Constructor
    public CuentaAhorros(double saldo) {
        super(saldo);
    }

    //Funcionalidad
    public void retirar(double dinero){
        if (getSaldo()- dinero >= 100){
            setSaldo(getSaldo()-dinero);
            System.out.println("Retiro realizado exitosamente");
        } else{
            System.out.println("Por favor tome considere que la cuenta no puede tener menos de $100:)");
        }
    }
}
