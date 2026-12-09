import java.util.Scanner;
public class vote {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your age:");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("entre citizenship:");
        String citizenship = sc.nextLine();
        if (age>=18) {
            System.out.println("eligble to vote");
            if("indian".equals(citizenship)){
                System.out.println("eligible to vote");
            }else{
                System.out.println("not eligible");
            }
            
        }else{
            System.out.println("not eligible");
        }
        sc.close();
    }
    
}
