import java.util.Scanner;
public class conditionalopt {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter your mark:");
        int mark = sc.nextInt();
        String result = (mark>=35) ? "pass":"fail";
        System.out.println(result);
    }
    
}
