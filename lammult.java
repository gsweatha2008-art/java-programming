import java.util.function.BiFunction;
import java.util.Scanner;
public class lammult {
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> mul = (a,b)->a*b;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a:");
        int a = sc.nextInt();
        System.out.println("enter b:");
        int b = sc.nextInt();
        int result = mul.apply(a,b);
        System.out.println("multiple:"+result);
    }
}
