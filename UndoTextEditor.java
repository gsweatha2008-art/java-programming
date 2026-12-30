
import java.util.*;

class UndoTextEditor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vector<String> actions = new Vector<>();
        Stack<String> stack = new Stack<>();

        System.out.print("Enter number of actions: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter action: ");
            String action = sc.nextLine();

            actions.add(action);
        }

        // Push actions into Stack
        for (String a : actions) {
            stack.push(a);
        }

        System.out.println("\nRecorded Actions: " + actions);

        if (!stack.empty()) {
            System.out.println("Most Recent Action: " + stack.peek());
        } else {
            System.out.println("No actions available!");
        }

        // Undo operation
        if (!stack.empty()) {
            System.out.println("Undo Action: " + stack.pop());
        } else {
            System.out.println("Nothing to undo!");
        }

        // Add new action
        System.out.print("Enter new action: ");
        String newAction = sc.nextLine();

        stack.push(newAction);

        System.out.println("After Push: " + stack);

        // Search action
        System.out.print("Enter action to search: ");
        String search = sc.nextLine();

        int result = stack.search(search);

        if (result != -1) {
            System.out.println("Action Found at Position: " + result);
        } else {
            System.out.println("Action Not Found!");
        }

        System.out.println("Is Stack Empty? " + stack.empty());

        System.out.println("Final Stack: " + stack);
        System.out.println("Original Vector: " + actions);

        sc.close();
    }
}