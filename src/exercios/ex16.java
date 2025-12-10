package exercios;
import java.util.Scanner;

public class ex16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double l1, l2, l3;

        System.out.println("Digite o primeiro lado do triângulo:  ");
        l1 = sc.nextDouble();

        System.out.println("Digite o segundo lado do triângulo:  ");
        l2 = sc.nextDouble();

        System.out.println("Digite o terceiro lado do triângulo:  ");
        l3 = sc.nextDouble();


        if (l1 <= 0 || l2 <= 0 || l3 <= 0) {
            System.out.println("Um triângulo não pode ter lados nulos ou negativos, tente novamente");
        } else if (l1 >= l2 + l3 || l2 >= l1 + l3 || l3 >= l1 + l2) {
            System.out.println("Esté triângulo não pode existir devido a somas de seus dois lados ser menor que o terceiro");
        }else if (l1 == l2 && l1 == l3) {
            System.out.println("O treiângulo é equilátero");
        }else if (l1 == l2 || l1 == l3 || l2 == l3) {
            System.out.println("O triângulo é isóceles");
        }else {
            System.out.println("O triângulo é escaleno");
        }
    }
}
