package exercios;
import java.util.Scanner;

public class ex17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double tempF, tempC;

        System.out.println("Digite a temperatura em Fahrenheit: ");
        tempF = Double.parseDouble(sc.nextLine().replace(",", "."));

        tempC = (5 * ( tempF-32) / 9);

        System.out.printf("A temperatura convertida para celsius é %.2f", tempC);
    }
}
