package producto;

public class Main {
    public static void main(String[] args) {
        Producto producto = new Producto("Teclado", 120000, 10);
        
        producto.vender(3);
        producto.mostrarInfo();
    }
}
