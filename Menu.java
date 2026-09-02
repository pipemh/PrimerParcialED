import java.util.Scanner;

public class Menu {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Ingrese la cantidad máxima de productos: ");
		int capacidad = sc.nextInt();
		sc.nextLine();

		Metodos[] productos = new Metodos[capacidad];
		int total = 0;

		while (true) {
			System.out.println();
			System.out.println("Menu");
			System.out.println("1 Agregar producto");
			System.out.println("2. Listar productos");
			System.out.println("3. Mostrar productos en oferta y cantidad");
			System.out.println("4. Salir");
			System.out.print("Seleccione una opción: ");

			int opcion = sc.nextInt();
			sc.nextLine();

			switch (opcion) {
				case 1:
					total = Metodos.agregarProducto(productos, total, sc);
					break;

				case 2:
					Metodos.listarProductos(productos, total);
					break;

				case 3:
					Metodos.mostrarOfertas(productos, total);
					break;

				case 4:
					System.out.println("Saliendo...");
					return;

				default:
					System.out.println("Opción inválida.");
			}
		}
	}
}
