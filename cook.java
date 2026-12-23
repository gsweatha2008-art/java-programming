abstract class food {
    //Instance variable
    String foodName;
    //constructor
    food(String foodName){
        this.foodName = foodName;
    }
    //abstract method
    abstract void preparefood();
}
//child class
class Pizza extends food{
    //constructor
    Pizza(){
        super("Pizza");
    }
    @Override
    void preparefood(){
        System.out.println("preparing:"+foodName);
        System.out.println("add cheese");
        System.out.println(foodName+"ready");
    }
}
class Burger extends food{
    Burger(){
        super("Burger");
    }
    @Override
    void preparefood(){
        System.out.println("preparing:"+foodName);
        System.out.println("add veggies");
        System.out.println(foodName+"ready");
    }
}
public class cook{
    public static void main(String[] args) {
        food f1 = new Pizza();
        food f2 = new Burger();
        //calling
        f1.preparefood();
        System.out.println();
        f2.preparefood();
    }
}
