// Main.java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca();

        Libro libro1 = new Libro(1, "La isla de la luna");
        Libro libro2 = new Libro(2, "Poemas del Corazon");

        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);

        int opcion = 0;

        while (opcion != 5) {

            System.out.println("1. Consultar");
            System.out.println("2. Prestar");
            System.out.println("3. Devolver");
            System.out.println("4. Inventario");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:

                    biblioteca.consultarLibros();
                    break;

                case 2:

                    System.out.print("ISBN: ");
                    int isbn1 = sc.nextInt();

                    biblioteca.prestarLibro(isbn1);
                    break;

                case 3:

                    System.out.print("ISBN: ");
                    int isbn2 = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Fecha limite: ");
                    String fecha = sc.nextLine();

                    biblioteca.devolverLibro(isbn2, fecha);
                    break;

                case 4:

                    biblioteca.verificarInventario();
                    break;

                case 5:

                    System.out.println("Fin del programa");
                    break;

                default:

                    System.out.println("Opcion invalida");
            }
        }
    }
}