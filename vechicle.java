abstract class travel {
    String brand;
    void start(){
        System.out.println("vechicle Started");
    }
    abstract void fueltype();
}
class car extends travel{
    void fueltype(){
        System.out.println("diesel");
    }
}
class bike extends travel{
    void fueltype(){
        System.out.println("petrol");
    }
}
public class vechicle{
    public static void main(String[] args) {
        travel c = new car();
        travel b = new bike();
        c.start();
        c.fueltype();
        b.fueltype();
    }
}