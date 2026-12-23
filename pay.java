class payment {
    void payy(String mode,double amount){
        System.out.println("Paying:" + amount +" via"+mode);
    }
}
class UpiPayment extends payment{
    @Override
    void payy(String mode,double amount){
        System.out.println("Zero-free UPI"+mode+" : "+ amount);
    } 
}
public class pay{
    public static void main(String[] agrs){
        payment p= new UpiPayment();
        p.payy("Gpay",1200.50);
    }
}