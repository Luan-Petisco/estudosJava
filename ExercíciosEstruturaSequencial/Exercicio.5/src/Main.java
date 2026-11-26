import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int code1, quantity1, code2, quantity2;
        double value1, value2, total;

        code1 = sc.nextInt();
        quantity1 = sc.nextInt();
        value1 = sc.nextDouble();

        code2 = sc.nextInt();
        quantity2 = sc.nextInt();
        value2 = sc.nextDouble();

        total = quantity1 * value1 + quantity2 * value2;

        System.out.printf("VALOR A PAGAR: R$ %.2f%n", total);

    }
}
