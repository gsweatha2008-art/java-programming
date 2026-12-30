
import java.util.*;

class CustomerServiceQueue {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<String> queue = new LinkedList<>();

        queue.add("Arun");
        queue.add("Banu");
        queue.add("Charan");
        queue.add("Divya");

        System.out.println("Initial Queue: " + queue);

        System.out.print("Enter customer to add first: ");
        String first = sc.nextLine();
        queue.addFirst(first);

        System.out.println("After addFirst: " + queue);

        System.out.print("Enter customer to add last: ");
        String last = sc.nextLine();
        queue.addLast(last);

        System.out.println("After addLast: " + queue);

        System.out.println("First Customer: " + queue.peekFirst());
        System.out.println("Last Customer: " + queue.peekLast());

        String served = queue.poll();

        if (served != null) {
            System.out.println("Served Customer: " + served);
        } else {
            System.out.println("Queue is empty!");
        }

        System.out.println("After Serving: " + queue);

        if (!queue.isEmpty()) {
            System.out.println("Removed Last: " + queue.removeLast());
        } else {
            System.out.println("Queue is empty!");
        }

        System.out.println("After removeLast: " + queue);

        System.out.print("Enter customer to search: ");
        String search = sc.nextLine();

        System.out.println("Customer Present: " + queue.contains(search));

        System.out.println("Remaining Customers: " + queue);
        System.out.println("Is Queue Empty? " + queue.isEmpty());

        sc.close();
    }
}
