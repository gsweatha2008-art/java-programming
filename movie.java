import java.util.*;
public class movie{
    public static void main(String[] args) {
        LinkedList<String>movies = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++){
            String movie = sc.nextLine();
            movies.add(movie);
        }
        System.out.println("Movies:"+movies);
        movies.addFirst("Leo");
        movies.addLast("Friends");
        movies.peek();
        movies.poll();
        movies.remove("GOAT");
        System.out.println(movies.contains("Amaran"));
        System.out.println(movies.size());
        System.out.println("Movies:"+movies);
        sc.close();
    }
}