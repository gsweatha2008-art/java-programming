import java.util.*;
public class emparraylist {
    public static void main(String[] args) {
        ArrayList<Integer> salary = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int employee = sc.nextInt();
        for(int i=0;i<employee;i++){
            System.out.println("enter salaries:");
            int salaries = sc.nextInt();
            salary.add(salaries);
        }
        System.out.println("employee salaries:"+salary);
        System.out.println("total salary count:"+salary.size());
        System.out.println(salary.contains(25000));
        salary.set(2,50000);
        System.out.println("final list:"+salary);
    }
}