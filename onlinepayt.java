import java.util.Scanner;
abstract class online {
    String paytype;
    Double amt;
    online(String paytype){
        this.paytype = paytype;
    }
    abstract void payingtype();   
}
class upi extends online{
    upi(){
        super("upi");
    }
    @Override
    void payingtype(){
        System.out.println("paytype:"+paytype);
        System.out.println("paying"+amt);
        System.out.println("upi pay succesfully");
    }
}
class netbank extends online{
    netbank(){
        super("net");
    }
    @Override
    void payingtype(){
        System.out.println("paying"+amt);
        System.out.println("upi pay succesfully");
    }
}
public class onlinepayt{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a amount:");
        Double amt =sc.nextDouble;
        

    }
}
