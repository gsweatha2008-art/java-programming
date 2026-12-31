class box <T> {
    T value;
    box(T value){
        this.value = value;
    }
    void display(){
        System.out.println("value:"+value);
    }
}
public class genericclass{
    public static void main(String[] args) {
        box<Integer> obj1 = new box<>(100);
        box<String> obj2 = new box<>("java");
        box<Double> obj3 = new box<>(89.07);
        obj1.display();
        obj2.display();
        obj3.display();

    }
}
