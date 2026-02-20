
import java.util.Scanner;

public class Main {

    private static Scanner sc;

    public static void main(String[] args) {
        sc = new Scanner(System.in);
        int g = sc.nextInt();

        Patterns pe = new Patterns();
        pe.triang(g);

    }

}