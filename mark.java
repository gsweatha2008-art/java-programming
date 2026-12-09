import java.util.Scanner;
public class mark {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark:");
        int mark = sc.nextInt();
        if(mark>=35){
            System.out.println("pass");
            if(mark>=75){
                System.out.println("Disincation");
            }
            else{
                System.out.println("No disnication");
            }
        }else{
            System.out.println("fail");
        }
        sc.close();
    }
    
}
