import java.util.Scanner;
import java.util.Arrays;
public class findduplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter element : ");
        int elements = sc.nextInt();
        int[] arr = new int[elements];
        for(int i = 0; i < elements; i++){
            arr[i] = sc.nextInt();        
        }
        Arrays.sort(arr);
        for(int i = 0; i < elements - 1; i++){
            if(arr[i]==arr[i+1]){
                System.out.println("Duplicate value : " + arr[i]);
            }
        }
        sc.close();
    }
}
