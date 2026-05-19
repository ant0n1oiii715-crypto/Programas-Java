import java.util.Scanner;

public class ConvertirNombres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre;

        while (true) {
            System.out.print("Ingresa un nombre completo en minúsculas (o 'salir' para terminar): ");
            nombre = sc.nextLine();

            if (nombre.equalsIgnoreCase("salir")) {
                System.out.println("Programa finalizado.");
                break;
            }

            System.out.println("Nombre en mayúsculas: " + nombre.toUpperCase());
        }
    }
}
