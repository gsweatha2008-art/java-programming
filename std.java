import java.util.Scanner;
class InvalidMarksException extends Exception{
    InvalidMarksException(String message){
        super(message);
    }
}
public class std {
    static void mark(int mark) throws InvalidMarksException{
        if (mark > 100 || mark <= 0){
            throw new InvalidMarksException("Check and enter valid mark");
        }
        else if(mark>35){
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        } 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter mark : ");
        int mark = sc.nextInt();
        sc.close();
        try{
            mark(mark);
        }
        catch(InvalidMarksException e){
            System.out.println(e.getMessage());
        }
    }
}


