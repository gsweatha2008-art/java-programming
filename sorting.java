import java.util.*;
public class sorting {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0;i<n;i++){
            System.out.println("mark:");
            int mark = sc.nextInt();
            marks.add(mark);
        }
        Collections.sort(marks);
        System.out.println("Ascending order:");
        System.out.println(marks);
        Collections.sort(marks,Collections.reverseOrder());
        System.out.println("Descending order:");
        System.out.println(marks);
        sc.close();
    }
}
