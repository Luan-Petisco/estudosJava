import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, in, out;
        n = sc.nextInt();
        in = 0;
        out = 0;

        for (int i=0; i < n; i++) {
            int num = sc.nextInt();
            if (num <= 20 && num >= 10) {
                in++;
            }
            else {
                out++;
            }
        }
        System.out.println(in + " in");
        System.out.println(out + " out");
    }
}
