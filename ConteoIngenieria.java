import java.text.Normalizer;
import java.util.Scanner;

public class ConteoIngenieria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa un texto largo: ");
        String texto = sc.nextLine();

        // Convertimos todo a minúsculas
        texto = texto.toLowerCase();

        // Normalizamos para quitar acentos
        texto = Normalizer.normalize(texto, Normalizer.Form.NFD);
        texto = texto.replaceAll("\\p{M}", ""); // elimina marcas de acento

        // Eliminamos signos de puntuación
        texto = texto.replaceAll("[^a-zA-Z\\s]", " ");

        // Dividimos en palabras
        String[] palabras = texto.split("\\s+");

        int contador = 0;
        for (String p : palabras) {
            if (p.equals("ingenieria")) { // ya sin acento
                contador++;
            }
        }

        System.out.println("La palabra 'ingeniería' aparece " + contador + " veces.");
    }
}
