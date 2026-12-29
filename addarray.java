import java.util.*; 
public class addarray {
    public static void main(String[] args) {
        List<Integer>validNumbers = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] numbers = input.split(" ");
        boolean hasInvalidInput = false;
        for(String num : numbers){
            try{
                validNumbers.add(Integer.parseInt(num));
            }
            catch(NumberFormatException e){
                hasInvalidInput = true;
            }
        }
        if(validNumbers.isEmpty()){
            System.out.println("no valid integer to calculate average");
        }
        else{
            double sum = 0;
            for (int number : validNumbers){
                sum += number;
            }
            double average = sum / validNumbers.size();
            System.out.println("average:"+average); 
        }
        sc.close();
    }
}
