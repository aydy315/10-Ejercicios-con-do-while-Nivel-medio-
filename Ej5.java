import java.util.Scanner;
import java.util.Random;
public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int secreto = rand.nextInt(100) + 1;
        int intento;
        do {
            System.out.print("Adivina el número (1-100): ");
            intento = sc.nextInt();

            if (intento < secreto) {
                System.out.println("Más alto");
            } else if (intento > secreto) {
                System.out.println("Más bajo");
            }

        } while (intento != secreto);
        System.out.println("¡Correcto!");
    }
}
