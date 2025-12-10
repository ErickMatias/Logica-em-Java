package exercios;
import java.util.Scanner;

public class ex21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double quociente, resto;
        int num1, num2;

        System.out.println("Digite um número: ");
        num1 = sc.nextInt();

        System.out.println("Digite um número: ");
        num2 = sc.nextInt();

        quociente = num1 / num2;
        resto = num1 % num2;

        System.out.printf("O quociente da divisão dos número é %.1f\n", quociente);
        System.out.printf("O resto da divisão dos número é %.1f", resto);

    }
}
