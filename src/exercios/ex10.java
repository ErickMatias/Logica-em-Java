package exercios;
import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double n1, n2, n3, media;

        System.out.println("Digite sua primeira nota: ");
        n1 = Double.parseDouble(sc.nextLine().replace(",", "."));

        System.out.println("Digite sua segunda nota: ");
        n2 = Double.parseDouble(sc.nextLine().replace("," , "."));

        System.out.println("Digite sua terceira nota: ");
        n3 = Double.parseDouble(sc.nextLine().replace(",", "."));

        media = (n1 + n2 + n3) / 3;

        System.out.printf("A média das suas notas é: %.1f", media);
    }
}
