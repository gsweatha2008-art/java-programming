class Animal {
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog says bow bow");
    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat says meowwwwwww");
    }
}
public class paentoverrider{
    public static void main(String[] agrs){
        Dog d = new Dog();
        Cat c = new Cat();
        d.sound();
        c.sound();
    }
}