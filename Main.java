//without inheritence
class Student1 {
    String college = "NGP college";
    void displayCollege() {
        System.out.println(college);
    }
}
class Teacher {
    String college = "Ngp college";
    void displayCollege() {
        System.out.println(college);
    }
}
public class Main {
    public static void main(String[] args) {
        Student1 s = new Student1();
        s.displayCollege();
        Teacher t = new Teacher();
        t.displayCollege();
    }
}