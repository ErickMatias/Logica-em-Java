package exercios;
import java.util.Scanner;

public class ex04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, ant, suc;

        System.out.println("Digite um número: ");
        num = sc.nextInt();
        ant = num - 1;
        suc = num + 1;

        System.out.printf("O antecessor de %d é %d\n", num, ant);
        System.out.printf("O sucessor de %d é %d", num, suc);

    }
}
