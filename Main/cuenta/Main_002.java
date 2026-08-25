package cuenta;
public class Main {
    public static void main(String[] args) {

        Cuenta Samuel = new Cuenta("Samuel", 1000000);
        Samuel.depositar(1000000);
        Samuel.retirar(10000);
        Samuel.mostrarInformacion();
}
}
