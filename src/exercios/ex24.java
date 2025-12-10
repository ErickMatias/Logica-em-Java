package exercios;

import java.util.Arrays;

public class ex24 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, -6, -7, -8, 9, -10};
        int[] resultado = new int[array.length];


        int positivo = 0;
        int negativo = 1;

        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 0) {
                if (positivo < array.length) {
                    resultado[positivo] = array[i];
                    positivo += 2;
                }
            } else {
                if (negativo < array.length) {
                    resultado[negativo] = array[i];
                    negativo += 2;
                }
            }
        }

        System.out.println(Arrays.toString(resultado));
    }
}
