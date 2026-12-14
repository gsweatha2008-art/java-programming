import java.util.Scanner;
public class addmatrix {
    public static void main(String[] agrs){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter rows:");
        int rows = sc.nextInt();

        System.out.print("enter cols:");
        int cols = sc.nextInt();

        int[][] A = new int[rows][cols];
        int[][] B = new int[rows][cols];
        int[][] C = new int[rows][cols];

        System.out.println("enter first matrix:");
        for(int i= 0;i<rows;i++){
            for(int j= 0;j<cols;j++){
                A[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter second matrix:");
        for(int i= 0;i<rows;i++){
            for(int j= 0;j<cols;j++){
                B[i][j] = sc.nextInt();
            }
        }
        for(int i = 0;i < rows;i++){
            for(int j = 0;j < cols;j++){
                C[i][j]=A[i][j]+B[i][j];
            }
        }
        System.out.println("addition result:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.println(C[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();        
    }
    
}
