import java.util.*;
public class withoutgenerics{
    public static void main(String[] args) {
        ArrayList marks=new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num:");
        int m = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<m;i++){
            System.out.println("enter :");
            String mark = sc.nextLine();
            marks.add(mark);
        }
        System.out.println(marks);


    }
}