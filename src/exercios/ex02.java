package exercios;
import java.util.Scanner;

public class ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;

        System.out.println("Digite um número: ");
        num = sc.nextInt();

        if (num / 2 == 0 && num > 0) {
            System.out.println("O número é par e positivo");
        } else if (num / 2 == 0 && num < 0) {
            System.out.println("O número é par e negativo");
        }else if (num / 2 != 0 && num > 0) {
            System.out.println("O numero é ímpar e positivo");
        }else if (num / 2 != 0 && num < 0) {
            System.out.println("O número é ímpar e negativo");
        }else {
            System.out.println("O número é zero");
        }

        sc.close();
    }
}
