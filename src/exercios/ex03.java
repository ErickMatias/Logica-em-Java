package exercios;
import java.util.Scanner;

public class ex03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.println("Digite um número: ");
        a = sc.nextInt();

        System.out.println("Digite um número: ");
        b = sc.nextInt();

        if (a == b) {
            c = a + b;
            System.out.printf("A soma de %d e %d é igual a %d", a, b, c);
        }else {
            c = a * b;
            System.out.printf("O produto de %d e %d é igual a %d", a, b, c);
        }
        sc.close();
    }
}
