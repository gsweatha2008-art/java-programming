//with inheritence
class emp{
    String name="zara";
    int emp_id=4376;
    void displayDetails(){
        System.out.println("name:" +name);
        System.out.println("emp_id:" +emp_id);
    }
}
class developer extends emp{

}
class manager extends emp{

}
public class employee{
    public static void main(String[] args){
        developer e = new developer();
        manager m = new manager();
        e.displayDetails();
        m.displayDetails();
    }
}


