import java.util.*;
public class iterator {

    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Akil");
        students.add("Bob");
        students.add("Charlie");
        students.add("Priya");

        Iterator<String> itr = students.iterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("Akil")){
                itr.remove();
            }
        }
        System.out.println("update student list:");
        System.out.println(students);
    }
}
    