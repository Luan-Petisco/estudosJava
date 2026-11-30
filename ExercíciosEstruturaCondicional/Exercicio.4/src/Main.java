import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x, y, duracao;
        x = sc.nextInt();
        y = sc.nextInt();

        if (x > y || x == 0) {
            duracao = 24 - (x - y);
        }
        else {
            duracao = y - x;
        }
        System.out.println("O JOGO DUROU " + duracao + " HORA(S)");
    }
}
