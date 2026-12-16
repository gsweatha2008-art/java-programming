public class withoutparameter {
    static int add(){
        int a = 10;
        int b = 7;
        int sum = a + b;
        return sum;
    }
    public static void main(String[] args) {
        int result = add();
        System.out.println("SUM : " + result);
    }
}