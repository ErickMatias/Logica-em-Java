package exercios;

public class ex18 {
    public static void main(String[] args) {
        int francisco, sarah;
        int anos = 0;

        francisco = 150;
        sarah = 110;

        while (sarah <= francisco) {
            francisco += 2;
            sarah += 3;
            anos++;
        }

        System.out.printf("Sarah será maior que francisco em %d anos", anos);
    }
}
