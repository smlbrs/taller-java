package Carro;

public class Main {
    public static void main(String[] args) {
        Vehiculo vehiculo = new Vehiculo("Toyota", 40);

        vehiculo.encender();
        vehiculo.acelerar(30);
        vehiculo.acelerar(20);
        vehiculo.cargarCombustible(10);
        vehiculo.mostrarEstado();
    }
}