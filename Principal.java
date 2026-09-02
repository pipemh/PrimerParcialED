import java.util.Scanner;

public class Principal {

      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de productos: ");
        int cantidad = sc.nextInt();
        sc.nextLine();
        
        Metodos[] productos = new Metodos[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nProducto " + (i + 1) + ":");
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Precio: ");
            double precio = sc.nextDouble();

            System.out.print("Está en oferta? (s/n): ");
            String ofertaStr = sc.next();
            boolean oferta = false;
            if (ofertaStr.equals("s")) {
                oferta = true;
            }
            sc.nextLine();

            productos[i] = new Metodos(nombre, precio, oferta);
        }

        System.out.println("\nProductos en oferta:");
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            if (productos[i].isOferta()) {
                contador = contador + 1;
                System.out.println("Nombre: " + productos[i].getNombre() + ", precio: " + productos[i].getPrecio());
            }
        }

        System.out.println("\nCantidad de productos en oferta: " + contador);

        sc.close();
    }
    
}
