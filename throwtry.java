public class throwtry {
    public static void main(String[] agrs){
        int age = 15;
        try{
            if(age <18){
                throw new ArithmeticException("not eligible to vote");
            }
            System.out.println("eligiblr to vote");
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        System.out.println("program completed");
    }
}