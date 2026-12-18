import java.util.Scanner;
public class fibonacci {
    static void fib(int n) {
        long a = 0;
        long b = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            long temp = a + b;
            a = b;
            b = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number :");
        int n = sc.nextInt();
        fib(n);
        sc.close();
    }
}

