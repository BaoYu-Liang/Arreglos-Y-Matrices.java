import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][5];
        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                System.out.print("Ingrese valor: ");
                int numero = sc.nextInt();
                matriz[fila][columna] = numero + (fila * columna);
            }
        }
        System.out.println("\nMatriz resultante:");
        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                System.out.print(matriz[fila][columna] + "\t");
            }
            System.out.println();
        }
    }
}