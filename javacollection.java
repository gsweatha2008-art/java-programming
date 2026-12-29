import java.util.Stack;
public class javacollection {
    public static void main(String[] args){
        Stack<Integer> s=new Stack();
        s.push(89);
        s.push(23);
        s.push(24);
        s.push(56);
        s.push(45);
        System.out.println("stack:" +s);
        System.out.println(s.pop());
        System.out.println(s.peek());
        System.out.println(s.empty());
        System.out.println(s.search(56));
    }
}

