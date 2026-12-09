import java.util.Scanner;
public class largestnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a:");
        int a = sc.nextInt();
        System.out.print("b:");
        int b = sc.nextInt();
        if(a>b){
            System.out.println("a is largest");
        }else{
            System.out.println("b is largest");
        }
        sc.close();
    }
    
}
