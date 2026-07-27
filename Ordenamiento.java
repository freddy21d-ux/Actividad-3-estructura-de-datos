//Ordenamiento
import java.util.Arrays;

public class Ordenamiento {
    public static void burbuja(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Intercambio de variables
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] numeros = {11, 5, 1, 13, 4, 2, 8, 6, 30, 10};
        System.out.println("Lista original: " + Arrays.toString(numeros));
        burbuja(numeros);
        System.out.println("Lista ordenada: " + Arrays.toString(numeros));
    }
}