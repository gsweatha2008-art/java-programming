import java.util.Scanner;
public class primeno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a num:");
        int num = sc.nextInt();
        int i = 0;
        for(i=1;i<=num;i++){
            if(num==2){
                System.out.println("primenumber");
                break;
            }else if(num<=1||num %2==0){
                System.out.println("not a primenumber");
                break;
            }
            
        }
        for(i=2;i<num;i++){
            if(num%i!=0){
                System.out.println("primenumber");
                break;
            }else{
                System.out.println("not a primenumber");
                break;
            }
           
        }
    
    }
    
}
