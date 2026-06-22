import java.util.Scanner;
public class Ej9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double precio, total = 0;
        char continuar;
        do {
            System.out.print("Precio del producto: ");
            precio = sc.nextDouble();
            total += precio;
            System.out.print("¿Agregar otro producto? (s/n): ");
            continuar = sc.next().charAt(0);
        } while (continuar == 's' || continuar == 'S');
        System.out.println("Total a pagar: " + total);
    }
}