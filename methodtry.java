import java.util.Scanner;
public class methodtry {
    static void checkage(int age)throws Exception{
        if(age < 18){
            throw new Exception("not eligible");
        }
        System.out.println("eligible for registration");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter age:");
        int age = sc.nextInt();
        try{
            checkage(age);
        }
        catch(Exception e){
            System.out.println("Error");
        }
        sc.close();
    }
}