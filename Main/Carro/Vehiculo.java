package Carro;
public class Vehiculo {
    private String marca;
    private int combustible;
    private int velocidad;
    private boolean encendido;
    private Motor motor;

    private class Motor {
        public void iniciar() {
            System.out.println("El motor fue iniciado correctamente.");
        }
    }

    public Vehiculo(String marca, int combustibleInicial) {
        this.marca = marca;
        this.combustible = combustibleInicial;
        this.velocidad = 0;
        this.encendido = false;
        this.motor = new Motor();
    }

    public void encender() {
        if (encendido) {
            System.out.println("El vehículo ya se encuentra encendido.");
            return;
        }
        motor.iniciar();
        this.encendido = true;
        System.out.println("El vehículo fue encendido.");
    }

    public void acelerar(int aumento) {
        if (!encendido) {
            System.out.println("No se puede acelerar: el vehículo está apagado.");
            return;
        }
        if (combustible < 5) {
            System.out.println("No hay suficiente combustible para acelerar.");
            return;
        }
        this.velocidad += aumento;
        this.combustible -= 5;
        System.out.println("Acelerando " + aumento + " km/h.");
    }

    public void cargarCombustible(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad de combustible a cargar debe ser mayor a cero.");
            return;
        }
        this.combustible += cantidad;
        System.out.println("Se cargaron " + cantidad + " unidades de combustible.");
    }

    public void mostrarEstado() {
        System.out.println("\n--- ESTADO DEL VEHÍCULO ---");
        System.out.println("Marca: " + marca);
        System.out.println("Velocidad actual: " + velocidad + " km/h");
        System.out.println("Combustible disponible: " + combustible);
        System.out.println("Estado del vehículo: " + (encendido ? "Encendido" : "Apagado"));
    }
}