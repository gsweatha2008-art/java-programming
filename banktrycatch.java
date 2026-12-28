import java.util.Scanner;
class InsufficientException extends Exception{
    InsufficientException(String message){
        super(message);
    }
}
public class banktrycatch {
    static void Account(double balance, double withdraw) throws InsufficientException{
        if (withdraw > balance || withdraw <= 0){
            throw new InsufficientException("Check and enter the amount");
        }
        System.out.println("balance is:"+(balance - withdraw));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter account balance : ");
        double balance = sc.nextDouble();
        System.out.println("Enter withdrawl amount : ");
        double withdraw = sc.nextDouble();
        sc.close();
        try{
            Account(balance,withdraw);
        }
        catch(InsufficientException e){
            System.out.println(e.getMessage());
        }
    }
}
