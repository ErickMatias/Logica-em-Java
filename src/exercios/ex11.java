package exercios;
import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double n1, n2, n3, n4, media;

        System.out.println("Digite sua primeira nota: ");
        n1 = Double.parseDouble(sc.nextLine().replace(",", "."));

        System.out.println("Digite sua segunda nota: ");
        n2 = Double.parseDouble(sc.nextLine().replace(",", "."));

        System.out.println("Digite sua terceira nota: ");
        n3 = Double.parseDouble(sc.nextLine().replace(",", "."));

        System.out.println("Digite sua quarta nota: ");
        n4 = Double.parseDouble(sc.nextLine().replace(",", "."));

        media = (n1 + n2 + n3 + n4) / 4;

        if (media >= 7) {
            System.out.printf("Sua média é %.1f e você foi aprovado", media);
        }else {
            System.out.printf("Sua média é %.1f e você foi reprovado", media);
        }
    }
}
