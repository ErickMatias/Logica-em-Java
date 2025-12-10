package exercios;
import java.util.Scanner;

public class ex05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salarioMin = 1293.20;
        double  salario, totSalario;

        System.out.println("Digite seu salario: ");
        salario = sc.nextDouble();

        totSalario = salario / salarioMin;

        System.out.printf("O usuário recebe um total de %.2f salários mínimos", totSalario);
    }
}
