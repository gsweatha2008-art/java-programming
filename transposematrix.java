import java.util.Scanner;
public class transposematrix {
    public static void main(String[] agrs){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter rows:");
        int rows = sc.nextInt();

        System.out.print("enter cols:");
        int cols = sc.nextInt();

        int[][] A = new int[rows][cols];
        int[][] transpose = new int[cols][rows];
        System.out.println("enter  matrix:");
        for(int i= 0;i<rows;i++){
            for(int j= 0;j<cols;j++){
                A[i][j] = sc.nextInt();
            }
        }
        for(int i= 0;i<rows;i++){
            for(int j= 0;j<cols;j++){
                transpose[j][i]= A[i][j];
            }
        }
        System.out.println("transpose matrix:");
        for(int i= 0;i<cols;i++){
            for(int j= 0;j<rows;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
    }
}    
    

