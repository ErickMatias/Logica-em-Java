package exercios;
import java.util.Scanner;

public class ex20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, resultado;

        System.out.print("Digite um número: ");
        num = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            resultado = num * i;
            System.out.printf("%d X %d = %d\n", num, i, resultado);
        }
    }
}
