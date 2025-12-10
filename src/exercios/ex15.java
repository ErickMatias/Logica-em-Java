package exercios;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua data de nascimento (DD-MM-AAAA): ");
        String dataTexto = sc.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate dataNascimento = LocalDate.parse(dataTexto, formatter);
        LocalDate hoje = LocalDate.now();

        Period idade = Period.between(dataNascimento, hoje);

        System.out.printf(
                "Idade exata: %d anos, %d meses e %d dias%n",
                idade.getYears(), idade.getMonths(), idade.getDays()
        );
    }
}
