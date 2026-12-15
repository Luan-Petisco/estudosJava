import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i=0; i < n; i++) {
            double x, y, div;
            x = sc.nextInt();
            y = sc.nextInt();
            div = x/y;

            if (y != 0) {
                System.out.printf("%.1f%n", div);
            }
            else {
                System.out.println("divisao impossivel");
            }

        }
    }
}
