import java.util.Scanner; 
/** @author Bao Yu Liang Farez */ 
public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[10];
        double suma = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese numero " + (i + 1) + ": ");
            numeros[i] = sc.nextDouble();
            suma += numeros[i];
        }
        double promedio = suma / numeros.length;
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}