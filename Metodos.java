import java.util.Scanner;

public class Metodos {
    private String nombre;
    private double precio;
    private boolean oferta;

    public Metodos(String nombre, double precio, boolean oferta) {
        this.nombre = nombre;
        this.precio = precio;
        this.oferta = oferta;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean isOferta() {
        return oferta;
    }

    public class ListarProductos {
    }

    public static int agregarProducto(Metodos[] productos, int total, Scanner sc) {
        if (total >= productos.length) {
            System.out.println("No se pueden agregar más productos.");
            return total;
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Precio: ");
        double precio = sc.nextDouble();

        System.out.print("Está en oferta? (s/n): ");
        String ofertaStr = sc.next();
        boolean oferta = false;
        if (ofertaStr.equals("s") || ofertaStr.equals("S")) {
            oferta = true;
        }
        sc.nextLine();

        productos[total] = new Metodos(nombre, precio, oferta);
        total = total + 1;
        System.out.println("Producto agregado.");
        return total;
    }

    public static void listarProductos(Metodos[] productos, int total) {
        if (total == 0) {
            System.out.println("No hay productos registrados.");
            return;
        }
        System.out.println("Lista de productos:");
        for (int i = 0; i < total; i++) {
            Metodos m = productos[i];
            String estado = "";
            if (m.isOferta()) {
                estado = "En oferta";
            } else {
                estado = "No en oferta";
            }
            System.out.println("- " + m.getNombre() + " | " + m.getPrecio() + " | " + estado);
        }
    }

    public static void mostrarOfertas(Metodos[] productos, int total) {
        int contador = 0;
        System.out.println("Productos en oferta:");
        for (int i = 0; i < total; i++) {
            if (productos[i].isOferta()) {
                contador = contador + 1;
                System.out.println("- " + productos[i].getNombre() + " (precio: " + productos[i].getPrecio() + ")");
            }
        }
        System.out.println("Cantidad de productos en oferta: " + contador);
    }

}
