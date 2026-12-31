import java.util.function.Consumer;
import java.util.Scanner;
public class evenoddlam {
    public static void main(String[] args) {
        Consumer<Integer> num = a ->{
        if(a%2==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
        };
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num");
        int a = sc.nextInt();
        num.accept(a);
        sc.close();
    }
}
