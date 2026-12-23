import java.util.Scanner;
class total {
    double total;
    void cal(int m1,int m2,int m3){
        total = m1+m2+m3;
        System.out.println("total mark:"+total);
    }
}
class average extends total{
    double avg;
    void cal(){
        avg = total/3;
        System.out.println("avg mark:"+avg);
    }
}
public class std{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("m1:");
        int m1 = sc.nextInt();
        System.out.println("m2:");
        int m2 = sc.nextInt();
        System.out.println("m3:");
        int m3 = sc.nextInt();
        average a = new average();
        a.cal(m1, m2, m3);
        a.cal();
        sc.close();
    }
}
