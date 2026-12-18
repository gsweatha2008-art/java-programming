import java.util.Scanner;
public class employeeclass {
    static int[] sal = new int[100];
    static int count = 0; 
    static void ename(String name) {
        System.out.println("Employee name : " + name);
    }
    static void salary(int s) {
        sal[count] = s; 
        count++;       
        System.out.println("Employee salary : " + s);
    }
    static void highestsal() {
        if (count == 0) {
            System.out.println("No salaries entered.");
            return;
        }
        int max = sal[0];
        for (int i = 1; i < count; i++) {
            if (sal[i] > max) {
                max = sal[i];
            }
        }
        System.out.println("\nHighest Salary : " + max);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine(); // Clear buffer
        for (int i = 1; i <= n; i++) {
            System.out.print("\nEnter name for employee " + i + ": ");
            String name = sc.nextLine();

            System.out.print("Enter salary for employee " + i + ": ");
            int s = sc.nextInt();
            sc.nextLine(); // Clear buffer
            ename(name);
            salary(s);
        }
        highestsal();
        sc.close();
    }
}




