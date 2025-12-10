package exercios;
import java.util.Scanner;

public class ex06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double num, reajuste;

        System.out.println("DIgite um valor: ");
        num = sc.nextDouble();

        reajuste =num + ( num * (5.0 / 100));

        System.out.printf("O valor que o usuário digitou com um reajuste de cicnco porcento é igual a %.2f", reajuste);

    }
}
