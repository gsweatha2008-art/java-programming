class animal {
    void eat(){
        System.out.println("animal is eating");
    }
}
class dog extends animal{
    void bark(){
        System.out.println("dog is barking");
    }
}
public class play{
    public static void main(String[] agrs){
        dog d = new dog();
        d.eat();
        d.bark();
    }
}
