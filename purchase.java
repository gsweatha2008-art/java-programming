import java.util.Scanner;
public class purchase {
   public static void main(String[] agrs){
    Scanner sc = new Scanner(System.in);
    System.out.print("enter amount:");
    int amount = sc.nextInt();
    sc.nextLine();
    System.out.print("enter membership:");
    String membership = sc.nextLine();
    if(amount>=5000){
        if(membership=="premium"){
            double discount = amount*0.02;
            double final1 = amount-discount;
            System.out.println("discount:"+discount);
            System.out.println("after discont:"+final1);
        }else{
            double discount = amount*0.01;
            double final2 = amount-discount;
            System.out.println("discount:"+discount);
            System.out.println("after discount:"+final2);
        }
    }else{
        if(amount>=2000){
            double discount = amount*0.05;
            double final3 = amount-discount;
            System.out.println("discount:"+discount);
            System.out.println("after discount:"+final3);
        }else{
            System.out.println("no discount");
        }
    }
    sc.close();

   }
}
