package cuenta;
public class Cuenta {

    private String titular;
    private double saldo;

    public Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        if(monto > 0) {
            this.saldo += monto;
    }
        System.out.println("deposito: " + monto);
    }
    public void retirar(double monto) {
        if (monto < 0)  {
            this.saldo -= monto;
    }
        System.out.println("retiro: " + monto);

    } 

    public void mostrarInformacion(){
        System.out.println("titular: " + this.titular);
        System.out.println("Saldo Actual: $" + this.saldo);
    }
}