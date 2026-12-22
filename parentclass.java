class parent {
    void display(){
        System.out.println("Parent class method");
    }
}
class child extends parent{
    void display(){
        System.out.println("Child class method");
    }
    void show(){
        display();
        super.display();
    }
}
public class parentclass{
    public static void main(String[] args) {
        child c = new child();
        c.show();
    }
}