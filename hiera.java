class bird{
    void bird(){
        System.out.println("birds fly");
    }
}
class eagle extends bird{
    void eat(){
        System.out.println("eagle eats snake");
    }
}
class parrot extends bird{
    void food(){
        System.out.println("parrot eats guava");
    }
}
public class hiera{
    public static void main(String[] args) {
        eagle e = new eagle();
        parrot p = new parrot();
        e.bird();
        e.eat();
        p.food();

    }
}
    

