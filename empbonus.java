
class EmployeeDetails {
    String employeeName;

    EmployeeDetails(String employeeName) {
        this.employeeName = employeeName;
    }

    void calculateSalary() {
        System.out.println("Calculating Salary");
    }
}

class FullTimeEmployee extends EmployeeDetails {
    double basicSalary, bonus;

    FullTimeEmployee(String name, double basicSalary, double bonus) {
        super(name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    void calculateSalary() {
        double salary = basicSalary + bonus;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + salary);
    }
}

class PartTimeEmployee extends EmployeeDetails {
    double hoursWorked, hourlyRate;

    PartTimeEmployee(String name, double hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    void calculateSalary() {
        double salary = hoursWorked * hourlyRate;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + salary);
    }
}

public class empbonus {
    public static void main(String[] args) {

        EmployeeDetails e;

        e = new FullTimeEmployee("Arun", 30000, 5000);
        e.calculateSalary();

        System.out.println();

        e = new PartTimeEmployee("Priya", 80, 200);
        e.calculateSalary();
    }
}
