abstract class employee {
    String name;
    int empid;
    String position;
    void work(){
        System.out.println("---employee details---");
    }
    abstract void working();
}
class manager extends employee{
    void working(){
        System.out.println("name:ram");
        System.out.println("empid:37421");
        System.out.println("position:manager");
        System.out.println("salary:50000");
    }
}
class HR extends employee{
    void working(){
        System.out.println("name:anu");
        System.out.println("empid:70152");
        System.out.println("position:HR");
        System.out.println("salary:90000");
    }
}
public class emp{
    public static void main(String[] args) {
        employee m = new manager();
        employee h = new HR();
        m.work();
        m.working();
        h.working();
    }
}