import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[12];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese numero positivo: ");
            int numero = sc.nextInt();
            numeros[i] = numero + i;
        }
        System.out.println("\nArreglo modificado:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }
    }
}