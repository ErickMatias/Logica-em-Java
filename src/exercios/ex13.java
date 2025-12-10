package exercios;
import java.util.Scanner;

public class ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nome;
        int idade;

        System.out.println("Digite seu nome: ");
        nome = sc.nextLine();

        System.out.println("Digite sua idade: ");
        idade = sc.nextInt();

        if (idade >= 18) {
            System.out.printf("Olá você se chama %s, tem %d anos, portanto é maior de idade", nome, idade);
        }else {
            System.out.printf("Olá você se chama %s, tem %d anos, portanto é menor de idade", nome, idade);
        }
    }
}
