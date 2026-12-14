import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i=0; i < n; i++) {

            double a, b, c, avg;
            a = sc.nextDouble();
            b = sc.nextDouble();
            c = sc.nextDouble();
            avg = (a * 2 + b * 3 + c * 5)/10;
            System.out.printf("%.1f%n", avg);

        }
    }
}
