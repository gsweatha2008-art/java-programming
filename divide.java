import java.util.Scanner;
public class divide {
    static void divide(double a,double b)throws Exception{
        if(b == 0){
            throw new ArithmeticException("Error");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a:");
        double a = sc.nextDouble();
        System.out.println("enter b:");
        double b = sc.nextDouble();
        double divide = a/b;
        System.out.println("divide:"+divide);
        try{
            divide(a,b);
        }
        catch(Exception e){
            System.out.println("Error");
        }
        sc.close();
    }
}