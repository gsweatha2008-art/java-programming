import java.util.Scanner;
public class password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter password:");
        String password = sc.nextLine();
        int p = password.length();
        if(p<=8){
            throw new IllegalArgumentException("password must contain atleast 8 character");
        }
        System.out.println("password accteped");
        sc.close();
    } 
}
