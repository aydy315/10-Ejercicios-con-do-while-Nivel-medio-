import java.util.Scanner;
public class Ej8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, intentos = 0;
        do {
            System.out.print("Ingresa un número positivo: ");
            num = sc.nextInt();
            intentos++;
        } while (num <= 0);
        System.out.println("Intentos realizados: " + intentos);
    }
}