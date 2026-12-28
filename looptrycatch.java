public class looptrycatch{
    public static void main(String[] args) {
        int totalamt = 5000;
        int quantity = 0;
        try{
            System.out.println("order process started");
            try{
                int priceperItem = totalamt / quantity;
                System.out.println("price for item:"+priceperItem);
            }
            catch(ArithmeticException e){
                System.out.println("Error:quantity cannot be zero");
            }
            System.out.println("order details checked");
            int[] orderIds = {101,102,103};
            System.out.println("orderIds:"+orderIds[5]);
        }
        catch(Exception e){
            System.out.println("Error:unable to process the order");
        }
        System.out.println("Application completed");
    }
}