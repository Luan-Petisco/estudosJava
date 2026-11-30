import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double salary, iof;
        salary = sc.nextDouble();

        if (salary < 2000) {
            System.out.println("Isento");
        }
        else if (salary > 2000 & salary <= 3000) {
            iof = (salary - 2000) * 0.08;
            System.out.printf("R$ %.2f%n", iof);
        }
        else if (salary > 3000 & salary <= 4500) {
            iof = (salary - 3000) * 0.18 + 80;
            System.out.printf("R$ %.2f%n", iof);
        }
        else if (salary > 4500) {
            iof = (salary - 4500) * 0.28 + 350;
            System.out.printf("R$ %.2f%n", iof);
        }

    }
}
