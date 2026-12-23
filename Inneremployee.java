class employee {
    void bonus(double salary){
        System.out.println("employee bonus");
    }
}
class manager extends employee{
    @Override
    void bonus(double salary){
        double bonus= salary*15/100;
        System.out.println("salary:"+bonus);
        System.out.println("manager bonus:"+bonus);
    }
}
public class Inneremployee {
    public static void main(String[] args) {
        manager m = new manager();
        m.bonus(50000);
    }
}