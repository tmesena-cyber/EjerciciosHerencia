public class Cuenta {
    //Atributos
    protected double saldo;

    //Constructores
    public Cuenta(double saldo) {
        this.saldo = saldo;
    }

    //Getters
    public double getSaldo() {
        return saldo;
    }

    //Setters
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //ToString
    @Override
    public String toString() {
        return "Cuenta{" +
                "saldo=" + saldo +
                '}';
    }

    //Equals
    public boolean equals(Cuenta cuenta){
        return saldo == cuenta.getSaldo();
    }

    //Funcionalidad
    public void depositar(double dinero){
        setSaldo(getSaldo() + dinero);
        System.out.println("Deposito realizado");
    }
    public void retirar(double dinero){
        setSaldo(getSaldo() - dinero);
        System.out.println("Retiro realizado");
    }

}