package exercios;
import java.util.Scanner;

public class ex23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double valorHora, salarioBruto, desconto, salarioLiquido;
        int aulas;
        double percentualINSS;

        System.out.print("Digite o valor da hora-aula: ");
        valorHora = sc.nextDouble();

        System.out.print("Digite o número de aulas no mês: ");
        aulas = sc.nextInt();

        System.out.print("Digite o percentual de desconto do INSS: ");
        percentualINSS = sc.nextDouble();

        salarioBruto = valorHora * aulas;
        desconto = salarioBruto * (percentualINSS / 100);
        salarioLiquido = salarioBruto - desconto;

        System.out.println("Salário bruto: R$ " + salarioBruto);
        System.out.println("Desconto INSS: R$ " + desconto);
        System.out.println("Salário líquido final: R$ " + salarioLiquido);
    }
}
