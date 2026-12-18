import java.util.Scanner;
public class sumofdigits {
    static void sum(int n){
        int sum = 0;
        while(n > 0){
            sum += n%10;
            n /= 10;
        }
        System.out.println("Sum of digits : " + sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number :");
        int n = sc.nextInt();
        sum(n);
        sc.close();
    }
}

