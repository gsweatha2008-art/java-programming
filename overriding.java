class calculator {
    int add (int a,int b){
        return a+b;
    }
    double add(double a,double b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
    double add(int a ,double b){
        return a+b;
    }
    double add(double b ,int a){
        return b+a;
    }
}
public class overriding {
    public static void main(String[] args) {
        calculator c = new calculator();
        System.out.println(c.add(2,5));
        System.out.println(c.add(7.7, 69.3));
        System.out.println(c.add(7, 35, 35));
        System.out.println(c.add(70.0,7.0));
        System.out.println(c.add(69.0, 8.0));
    }
}