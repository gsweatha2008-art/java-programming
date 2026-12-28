import java.util.Scanner;
public class product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("quantity:");
        int Q = sc.nextInt();
        int cost = 100;
        if(Q<=0){
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        int total  = Q*cost;
        System.out.println("balance amt:"+total);
        sc.close();
    } 
}
