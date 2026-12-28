import java.util.Scanner;

public class trycatch {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        try {
            System.out.println("Name:");
            String name = sc.nextLine();
            try {
                System.out.println("Enter salary:");
                double salary =sc.nextDouble();
                System.out.println("Enter bonus:");
                double bonus = sc.nextDouble();
                double finalsalary = salary+bonus;
                System.out.println(finalsalary); 
            } catch (NumberFormatException e) {
                System.out.println("Inner: Invalid numeric input");
            }
        } catch (Exception e) {
            System.out.println("Invalid Employee detail ");
        }
        System.out.println("Employee Details Verified");
        sc.close();
    }
}
  