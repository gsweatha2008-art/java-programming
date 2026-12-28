import java.io.*;
public class error {
    public static void main(String[] agrs){
        try{
            int a = 10;
            int b = 0;
            int c = a/b;
            System.out.println(c);
        }
        catch(ArithmeticException e){
            System.out.println("error");
        }
    }
}
