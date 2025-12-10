package exercios;
import java.sql.SQLOutput;
import java.util.Scanner;

public class ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, aux;

        System.out.println("Digite o valor de A: ");
        a = sc.nextInt();

        System.out.println("Digite o valor de B: ");
        b = sc.nextInt();

        System.out.printf("Os valore de A e B são respectivamente %d e %d\n", a, b);

        aux = a;
        a = b;
        b = aux;

        System.out.printf("Invertendo os valores de A e B temos A valendo %d e B valendo %d", a, b);
    }
}
