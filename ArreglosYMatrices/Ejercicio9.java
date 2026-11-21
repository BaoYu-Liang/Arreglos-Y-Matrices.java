import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[5][5];
        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                System.out.print("Ingrese valor: ");
                matriz[fila][columna] = sc.nextInt();
            }
        }
        int mayor = matriz[0][0];
        int menor = matriz[0][0];
        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                if (matriz[fila][columna] > mayor) {
                    mayor = matriz[fila][columna];
                }
                if (matriz[fila][columna] < menor) {
                    menor = matriz[fila][columna];
                }
            }
        }
        System.out.println("Mayor valor: " + mayor);
        System.out.println("Menor valor: " + menor);
    }
}