import java.util.*;
public class linkedhashset {
    public static void main(String[] args) {
        LinkedHashSet<String> movie = new LinkedHashSet<>();
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<m;i++){
            System.out.println("enter movies:");
            String movies = sc.nextLine();
            movie.add(movies);
        }
        System.out.println("available movie:"+movie);
        System.out.println("movie:"+movie.contains("OM"));
        System.out.println("movie:"+movie.remove("RRR"));
        System.out.println("no of movie:"+movie.size());
        System.out.println("after deleting movie:"+movie);
        sc.close();
    }
}
