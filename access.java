import java.util.*;
public class access {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Starberry");
        fruits.add("Pineapple");
        fruits.add("Watermelon");
        System.out.println("fruits:"+fruits);
        fruits.set(1,"guva");
        System.out.println(fruits.contains("Pineapple"));
        fruits.remove(3);
        System.out.println("final list:"+fruits);
    }
}
