import java.util.*;
public class previous {
    public static void main(String[] args) {
        ArrayList<String> subjects = new ArrayList<>();
        subjects.add("python");
        subjects.add("java");
        subjects.add("C");
        subjects.add("C++");
        subjects.add("R");
        ListIterator<String> itr = subjects.listIterator();
        System.out.println("forward drection:");
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        System.out.println();
        System.out.println("backward direction:");
        while(itr.hasPrevious()){
            System.out.println(itr.previous());
        }
    }
}
    
