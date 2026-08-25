public class Producto {
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
        public void vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a vender debe ser mayor a cero.");
        }
        if (cantidad > 0 ) {
            this.stock -= cantidad;
            System.out.println("Venta realizada: " + cantidad + " unidades.");
        }
    }
    public void mostrarInfo() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: $" + this.precio);
        System.out.println("Stock actual: " + this.stock);
    }
    }