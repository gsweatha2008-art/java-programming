import java.util.Scanner;
public class bankingtrycatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter balance amt:");
        double balance = sc.nextDouble();
        System.out.println("enter withdrawal amt:");
        double withdrawal = sc.nextDouble();
        if(withdrawal > balance || withdrawal <=0){
            throw new IllegalArgumentException("check enter amt");
        }
        balance = balance-withdrawal;
        System.out.println("balance amt:"+balance);
        sc.close();
    } 
}
