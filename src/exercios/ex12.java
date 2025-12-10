package exercios;
import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double valorProduto, desconto, valorTotal, juros;
        int opcao, parcelas;

        System.out.println("Digite o valor de seu produto: ");
        valorProduto = Double.parseDouble(sc.nextLine().replace(",", "."));

        System.out.print("Deseja pagar de que maneira:\n" +
                "[1] À vista no pix ou dinheiro\n" +
                "[2] À vista no cartão de crédito\n" +
                "[3] Parcelado no cartão: ");
        opcao = sc.nextInt();


        if (opcao == 1) {
            desconto = valorProduto * 0.15;
            valorTotal = valorProduto - desconto;
            System.out.printf("Por ter escolhido a 1° opção, você recebeu um desconto de R$%.2f sendo o valor total igual a R$%.2f", desconto, valorTotal);
        }else if (opcao == 2) {
            desconto = valorProduto * 0.10;
            valorTotal = valorProduto - desconto;
            System.out.printf("Por ter escolhido a 2° opção, você recebeu um desconto de R$%.2f sendo o valor total igual a R$%.2f", desconto, valorTotal);
        }else if (opcao == 3) {
            System.out.println("Deseja pagar em quantas parcelas: ");
            parcelas = sc.nextInt();

            if (parcelas == 1) {
                System.out.println("ERROR, não pode escolher apenas 1 parcela, aumente a quantidade ou mude a forma de pagamento");
            }else if (parcelas == 2) {
                System.out.printf("Seu produto sairá por um total de %.2f sem descontos e sem juros", valorProduto);
            }else {
                juros = valorProduto * 0.10;
                valorTotal = valorProduto + juros;
                System.out.printf("Por ter escolhido a 3° opção, e por parcelar deve pagar um juros de R$%.2f sendo o valor total igual a R$%.2f", juros, valorTotal);
            }
        }
    }
}
