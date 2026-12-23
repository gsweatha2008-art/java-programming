class vechical  {
    void sound(){
        System.out.println("vechile sound");
    }
}
class Bus extends vechical{
    @Override
    void sound(){
        System.out.println("bus sound");
    }
}
class Car extends vechical{
    @Override
    void sound(){
        System.out.println("car sound");
    }
}
class Bike extends vechical{
    @Override
    void sound(){
        System.out.println("bike sound");
    }
}
public class override{
    public static void main(String[] agrs){
        Bus b = new Bus();
        Car c = new Car();
        Bike B = new Bike();
        b.sound();
        c.sound();
        B.sound();
    }
}
