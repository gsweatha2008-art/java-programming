import java.util.*;
class MovieWatchlist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> movies = new ArrayList<>();
        movies.add("Vikram");
        movies.add("Jailer");
        movies.add("Leo");
        movies.add("Master");
        System.out.println("Initial Watchlist: " + movies);
        System.out.print("Enter position to add movie: ");
        int position = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter movie name: ");
        String movie = sc.nextLine();
        if (position >= 0 && position <= movies.size()) {
            movies.add(position, movie);
        } else {
            System.out.println("Invalid position!");
        }
        System.out.println("Watchlist: " + movies);
        System.out.print("Enter movie to remove: ");
        String remove = sc.nextLine();
        movies.remove(remove);
        System.out.print("Enter movie to search: ");
        String search = sc.nextLine();
        System.out.println("Movie Present: " + movies.contains(search));
        System.out.print("Enter index to display movie: ");
        int index = sc.nextInt();
        if (index >= 0 && index < movies.size()) {
            System.out.println("Movie: " + movies.get(index));
        } else {
            System.out.println("Invalid index!");
        }
        Collections.sort(movies);
        System.out.println("Sorted Watchlist: " + movies);
        System.out.println("Total Movies: " + movies.size());
        sc.close();
    }
}