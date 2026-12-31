import java.util.function.Consumer;
import java.util.Scanner;
public class stdlam {
    public static void main(String[] args) {
        Consumer<String>display  = name->{
            Scanner sc = new Scanner(System.in);
            System.out.println("enter num");
            int num = sc.nextInt();
            sc.nextLine();
            for(int i = 0;i < num;i++){
                System.out.println("enter name:");
                String n = sc.nextLine();
            }
        };
    }
}
