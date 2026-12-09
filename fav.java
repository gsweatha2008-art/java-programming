import java.util.Scanner;
public class fav {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your fav colour:");
        String colour = sc.nextLine();
          
        System.out.println("Enter your fav animal:");
        String animal = sc.nextLine();

        System.out.println("Enter your fav number:");
        int number = sc.nextInt();


        System.out.println(colour);
        System.out.println(animal);
        System.out.println(number);
        sc.close();
    }
    
}
