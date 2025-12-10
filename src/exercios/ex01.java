package exercios;
import java.util.Scanner;


public class ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c;
        int soma;

        System.out.println("Digite um número: ");
        a = sc.nextInt();

        System.out.println("Digite um número: ");
        b = sc.nextInt();

        System.out.println("Digite um número: ");
        c = sc.nextInt();

        soma = a + b;

        if (soma < c){
            System.out.printf("A soma de %d e %d é menor que %d", a,b,c);
        }else {
            System.out.printf("A soma de %d e %d é maior que %d", a,b,c);
        }
        sc.close();
    }
}
