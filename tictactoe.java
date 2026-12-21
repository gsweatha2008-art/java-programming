
import java.util.Scanner;
import java.util.Random;

class TicTacToe {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        char[] a = {'1','2','3','4','5','6','7','8','9'};

        for (int i = 0; i < 9; i++) {

            System.out.println(a[0] + "|" + a[1] + "|" + a[2]);
            System.out.println("-----");
            System.out.println(a[3] + "|" + a[4] + "|" + a[5]);
            System.out.println("-----");
            System.out.println(a[6] + "|" + a[7] + "|" + a[8]);

            int n;
            char p;

            if (i % 2 == 0) {
                p = 'X';
                System.out.println("Enter position (1-9):");
                n = sc.nextInt() - 1;
            } else {
                p = 'O';
                do {
                    n = r.nextInt(9);
                } while (a[n] == 'X' || a[n] == 'O');

                System.out.println("Computer selected: " + (n + 1));
            }

            if (n >= 0 && n < 9 && a[n] != 'X' && a[n] != 'O') {
                a[n] = p;
            } else {
                System.out.println("Invalid position!");
                i--;
            }
        }

        System.out.println("Game Over!");
        sc.close();
    }
}
