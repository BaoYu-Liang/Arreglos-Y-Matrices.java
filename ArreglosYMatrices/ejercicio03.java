import java.util.Scanner;

public class ejercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[15];
        int mayor, menor;
        int posMayor = 0, posMenor = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese numero: ");
            numeros[i] = sc.nextInt();
        }
        mayor = numeros[0];
        menor = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posMayor = i;
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
                posMenor = i;
            }
        }
        System.out.println("Mayor: " + mayor);
        System.out.println("Posicion del mayor: " + posMayor);
        System.out.println("Menor: " + menor);
        System.out.println("Posicion del menor: " + posMenor);
    }
}