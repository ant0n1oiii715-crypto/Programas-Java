import java.time.LocalDate;
import java.util.Scanner;

public class ConversionFechas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa una fecha (YYYY-MM-DD): ");
        String fechaStr = sc.nextLine();

        LocalDate fecha = LocalDate.parse(fechaStr);

        LocalDate semanaDespues = fecha.plusWeeks(1);
        LocalDate mesAntes = fecha.minusMonths(1);

        System.out.println("Una semana después: " + semanaDespues);
        System.out.println("Un mes antes: " + mesAntes);
    }
}
