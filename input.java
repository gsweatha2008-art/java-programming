import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter our name:");
        String name = sc.nextLine();
        
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        
        System.out.println("Enter your marks:");
        double marks = sc.nextDouble();
        
        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        
        System.out.println("Enter your fav colour:");
        String colour = sc.nextLine();
          
        System.out.println("Enter your fav number:");
        int number = sc.nextInt();

        System.out.println("Enter your fav animal:");
        String animal = sc.nextLine();

        System.out.println(colour);
        System.out.println(number);
        System.out.println(animal);
        sc.close();


    }
    
}
