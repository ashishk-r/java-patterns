
public class Patterns {
    void triang(int e) {
        for (int r = 1; r <= 3; r++) {
            for (int k = 1; k <= e; k++) {
                if (((r == 1) && ((k % 4) == 3)) || ((r == 2) && ((k % 2) == 0)) || ((r == 3) && ((k % 4) == 1))) {
                    System.out.print("*");
                }

                else {
                    System.out.print(" ");
                }
            }
            System.out.println();

        }

    }

}
