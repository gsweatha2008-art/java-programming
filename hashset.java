import java.util.*;
public class hashset {
    public static void main(String[] args) {
        HashSet<String> course = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++){
            System.out.println("enter course:");
            String courses = sc.nextLine();
            course.add(courses);
        }
        System.out.println("available course:"+course);
        System.out.println("course:"+course.contains("HDML"));
        System.out.println("course:"+course.remove("c++"));
        System.out.println("no of course:"+course.size());
        System.out.println("after deleting course:"+course);
        sc.close();
    }
}
