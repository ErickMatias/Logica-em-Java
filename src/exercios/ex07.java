import java.util.Scanner;

    public class ex07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean v1, v2;

        System.out.print("Digite o primeiro valor (true/false): ");
        v1 = sc.nextBoolean();

        System.out.print("Digite o segundo valor (true/false): ");
        v2 = sc.nextBoolean();

        if (v1 && v2) {
            System.out.println("Ambos são VERDADEIRO.");
        }
        else if (!v1 && !v2) {
            System.out.println("Ambos são FALSO.");
        }
        else {
            System.out.println("Os valores são diferentes (um é verdadeiro e o outro é falso).");
        }

        sc.close();
    }
}