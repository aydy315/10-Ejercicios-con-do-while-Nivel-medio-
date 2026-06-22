import java.util.Scanner;
public class Ej10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double celsius, fahrenheit;
        char continuar;
        do {
            System.out.print("Ingresa temperatura en Celsius: ");
            celsius = sc.nextDouble();
            fahrenheit = (celsius * 9 / 5) + 32;
            System.out.println("Fahrenheit: " + fahrenheit);
            System.out.print("¿Deseas continuar? (s/n): ");
            continuar = sc.next().charAt(0);
        } while (continuar == 's' || continuar == 'S');
        System.out.println("Programa finalizado");
    }
}