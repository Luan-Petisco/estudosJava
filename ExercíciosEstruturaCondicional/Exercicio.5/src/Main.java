import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner (System.in);
        int quantity, code;
        code = sc.nextInt();
        quantity = sc.nextInt();
        double total = 0;
        
        switch(code) {
            case 1:
                total = 4.00 * quantity;
                break;
            case 2:
                total = 4.50 * quantity;
                break;
            case 3:
                total = 5.00 * quantity;
                break;
            case 4:
                total = 2.00 * quantity;
                break;
            case 5:
                total = 1.50 * quantity;
                break;
        }

        System.out.printf("Total: R$ %.2f%n", total);

    }
}
