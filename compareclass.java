import java.util.*;
class student implements Comparable<student>{
    int id;
    String name;
    int mark;
    student(int id, String name, int mark){
        this.id = id;
        this.name = name;
        this.mark = mark;
    }
    public int compareTo(student s){
        return this.mark - s.mark;
    }
}
public class compareclass {
    public static void main(String[] args) {
        ArrayList<student> std = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number studnts : ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++){
            System.out.print("ID : ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("NAME : ");
            String name = sc.nextLine();
            System.out.print("MARK : ");
            int mark = sc.nextInt();
            std.add(new student(id,name,mark));
        }
        Collections.sort(std);

        System.out.println("Students sorted by marks:");
        for(student s : std){
            System.out.println(s.id + " " + s.name + " " + s.mark);
        }
        sc.close();
    }
}




