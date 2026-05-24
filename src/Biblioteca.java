// Biblioteca.java
public class Biblioteca {

    Libro[] libros = new Libro[10];
    int contador = 0;

    public void agregarLibro(Libro libro) {

        libros[contador] = libro;
        contador++;
    }

    public void consultarLibros() {

        for (int i = 0; i < contador; i++) {

            System.out.println("ISBN: " + libros[i].isbn);
            System.out.println("Titulo: " + libros[i].titulo);
            System.out.println("Prestado: " + libros[i].prestado);
            System.out.println("----------------");
        }
    }

    public void prestarLibro(int isbn) {

        for (int i = 0; i < contador; i++) {

            if (libros[i].isbn == isbn) {

                if (!libros[i].prestado) {

                    libros[i].prestado = true;
                    System.out.println("Libro prestado");

                } else {

                    System.out.println("Ya esta prestado");
                }
            }
        }
    }

    public void devolverLibro(int isbn, String fechaLimite) {

        for (int i = 0; i < contador; i++) {

            if (libros[i].isbn == isbn) {

                libros[i].prestado = false;

                System.out.println("Libro devuelto");

                if (!fechaLimite.equals("2026-05-23")) {

                    System.out.println("Multa por retraso");
                }
            }
        }
    }

    public void verificarInventario() {

        int disponibles = 0;

        for (int i = 0; i < contador; i++) {

            if (!libros[i].prestado) {

                disponibles++;
            }
        }

        System.out.println("Disponibles: " + disponibles);
    }
}