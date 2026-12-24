import java.util.Scanner;
class Employee {
    protected String name;
    protected double bsalary;
    Employee(String n, double s) {
        name = n;
        bsalary = s;
    }
    double calculatesalary() {
        return bsalary;
    }
}
class manager extends Employee {
    manager(String n, double s) {
        super(n, s);
    }
    @Override
    double calculatesalary() {
        double salary = bsalary + (1.20 * bsalary);
        return salary;
    }
}
class intern extends Employee {
    intern(String n, double s) {
        super(n, s);
    }
    @Override
    double calculatesalary() {
        double salary = bsalary + (0.50 * bsalary);
        return salary;
    }
}
public class working {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of employees :");
        int n = sc.nextInt();
        Employee[] e = new Employee[n];
        for (int i = 0; i < n; i++) {
            System.out.println("enter employee type(e/m/i) :");
            char choice = sc.next().charAt(0);
            sc.nextLine();
            System.out.println("Enter employee " + (i + 1) + " details :");
            System.out.println("Enter employee name :");
            String name = sc.nextLine();
            System.out.println("Enter salary :");
            double salary = sc.nextDouble();
            if (choice == 'm') {
                e[i] = new manager(name, salary);
            } else if (choice == 'i') {
                e[i] = new intern(name, salary);
            } else {
                e[i] = new Employee(name, salary);
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println(e[i].name + " " + e[i].calculatesalary());
        }
        sc.close();
    }
}