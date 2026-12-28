import java.io.*;
public class multipleerror {
    public static void main(String[] args) {
        int[] numbers = {10,20,30};
        try{
            int result = 10/0;
            System.out.println(result);
        }
        catch(ArithmeticException e){
            System.out.println("cannot divide by 0");
        }
        try{
        System.out.println(numbers[5]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("invalid array index");
        }
        System.out.println("program completed");
    }
}
