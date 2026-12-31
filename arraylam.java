import java.util.*;
import java.util.ArrayList;
public class arraylam{
    public static void main(String[] args){
        ArrayList <String> name = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter total number of values:");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < n; i++){
            String input = sc.nextLine();
            name.add(input);
        }
        System.out.println("NAMES :");
        name.forEach(x -> System.out.println(x));
        sc.close();
    }
}