import java.util.Scanner;
public class maxmatrix {
    public static void main(String[] agrs){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows:");
        int rows = sc.nextInt();
        System.out.println("enter columns:");
        int cols=sc.nextInt();
        int[][]arr = new int[rows][cols];
        System.out.println("enter matrix elements:");
        for(int i=0;i <rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int max = arr[0][0];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(max<arr[i][j]){
                    max=arr[i][j];
                }

            }
        }
        System.out.println("largest number:"+max);
        sc.close();   
        
        
    }
    
    
    
}
