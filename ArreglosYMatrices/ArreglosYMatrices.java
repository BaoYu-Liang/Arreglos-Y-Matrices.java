package arreglos.y.matrices;
import java.util.Scanner; 
/** @author Bao Yu Liang Farez */ 
public class ArreglosYMatrices {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int[] numeros = new int[10];
            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Numero para la posicion " + i + ": ");
                numeros[i] = sc.nextInt();
            }
            System.out.println("Valores almacenados:");
            for (int i = 0; i < numeros.length; i++) {
                System.out.println("Posicion " + i + ": " + numeros[i]);
            }
        }
    }
}