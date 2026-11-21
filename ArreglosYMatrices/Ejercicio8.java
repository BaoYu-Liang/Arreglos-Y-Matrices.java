import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        int sumaDiagonal = 0;
        for (int fila = 0; fila < 4; fila++) {
            for (int columna = 0; columna < 4; columna++) {
                System.out.print("Ingrese valor: ");
                matriz[fila][columna] = sc.nextInt();
            }
        }
        System.out.println("Diagonal principal:");

        for (int i = 0; i < 4; i++) {
            System.out.println(matriz[i][i]);
            sumaDiagonal += matriz[i][i];
        }
        System.out.println("Suma diagonal: " + sumaDiagonal);
    }
}