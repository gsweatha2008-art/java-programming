import java.util.Scanner;
public class area {
    static void circle(double r){
        double area = 3.14*r*r;
        System.out.println("area of circle:"+area);
    }
    static void rectangle(double l,double b){
        double area = l*b;
        System.out.println("area of rectangle:"+area);
    }
    static void square(double a){
        double area = a*a;
        System.out.println("area of square:"+area);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter riadus:");
        double r = sc.nextDouble();
        System.out.println("enter length:");
        double l = sc.nextDouble();
        System.out.println("enter breadth:");
        double b = sc.nextDouble();
        System.out.println("enter a :");
        double a = sc.nextDouble();
        circle(r);
        rectangle(l,b);
        square(a);
        sc.close();
    }
    
}

