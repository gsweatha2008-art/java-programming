public class employee {
    String name;
    int age;
    double salary;
    employee(String n,int a,double s){
        name = n;
        age = a;
        salary =s;
    }
    void display(){
        System.out.println("employee name:"+name);
        System.out.println("age:"+age);
        System.out.println("salary:"+salary);
    }
    public static void main(String[] args) {
        employee s1 = new employee("abc",21,50000);
        employee s2 = new employee("xyz",22,10000);
        s1.display();
        s2.display();


    }
    
}
