import java.util.Scanner;

public class dowhile2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("--colour--");
            System.out.println("black");
            System.out.println("red");
            System.out.println("white");
            System.out.println("brown");
            choice = sc.nextInt();
        }while(choice != 0);
        System.out.println("Program Exited");
        sc.close();
    }
}
