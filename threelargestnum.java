import java.util.Scanner;
public class threelargestnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a:");
        int a = sc.nextInt();
        System.out.print("b:");
        int b = sc.nextInt();
        System.out.print("c:");
        int c = sc.nextInt();
        if((a>b && a>c )|| b>a && b>c){
            if(a>b){
                System.out.println("a is largest");
            }else{
                System.out.println("b is largest");
            }
        }else{
            System.out.println("c is largest");
        }
        sc.close();
    }
    
}
