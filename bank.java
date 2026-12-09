import java.util.Scanner;
public class bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter num:");
        int num = sc.nextInt();
        double totalamt = 97562.546;
        switch(num){
            case 1:
                System.out.println("deposit");
                double deposit = sc.nextDouble();
                totalamt+=deposit;
                System.out.println("bank balance:"+totalamt);
                break;
            case 2:
                System.out.println("withdraw");
                double withdraw = sc.nextDouble();
                totalamt-=withdraw;
                System.out.println("bank balance:"+totalamt);
                break;
            case 3:
                System.out.println("check balance");
                System.out.println("bank balance:"+totalamt);
                break;
            case 4:
                System.out.println("tranfer");
                double tranfer = sc.nextDouble();
                totalamt-=tranfer;
                System.out.println("bank balance:"+totalamt);
                break;
            default:
                System.out.println("enter a valid number");

        }

    }
}
