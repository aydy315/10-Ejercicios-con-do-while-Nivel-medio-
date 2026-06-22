import java.util.Scanner;
public class Ej4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("1. Opción 1");
            System.out.println("2. Opción 2");
            System.out.println("0. Salir");
            System.out.print("Elige: ");
            opcion = sc.nextInt();
        } while (opcion != 0);
        System.out.println("Fin del programa");
    }
}