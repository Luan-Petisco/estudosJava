import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double pi, a, b, c, triangle, circle, trapeze, square, rectangle;
        pi = 3.14159;
        a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();
        triangle = a * c / 2;
        circle = pi * (c * c);
        trapeze = (a + b) * c / 2;
        square = b * b;
        rectangle = a * b;

        System.out.printf("TRIANGULO: %.3f%nCIRCULO: %.3f%nTRAPEZIO: %.3f%nQUADRADO: %.3f%nRETANGULO: %.3f%n", triangle, circle, trapeze, square, rectangle);



    }
}
