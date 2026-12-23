abstract class vechicle{
    void start(){
        System.out.println("starting");
    }
}
class car extends vechicle{
    void drive(){
        System.out.println("moving");
    }
}
public class parent {
    public static void main(String[] args) {
        car c = new car();
        c.start();
        c.drive();
    }
}