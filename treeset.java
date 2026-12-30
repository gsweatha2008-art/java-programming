import java.util.*;
public class treeset {
    public static void main(String[] args) {
        TreeSet<Integer> num = new TreeSet<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter total nums : ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter tree values : ");
        for(int i = 0; i < n; i++){
            int val = sc.nextInt();
            num.add(val);
        }
        System.out.println("Asscending order");
        System.out.println(num);
        System.out.println("descending order");
        System.out.println(num.descendingSet());
        System.out.println("Smallest value");
        System.out.println(num.first());
        System.out.println("Largest value");
        System.out.println(num.last());
        sc.close();
    }
}




