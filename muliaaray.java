import java.util.Scanner;
public class muliaaray {
    public static void main(String[] agrs){
        Scanner sc = new  Scanner (System.in);
        System.out.print("enter block:");
        int block = sc.nextInt();
        System.out.print("enter rows:");
        int rows = sc.nextInt();
        System.out.print("ener columns:");
        int columns = sc.nextInt();
        int[][][]arr =new int [block][rows][columns];
        System.out.println("array element");
        for(int i = 0; i <block;i++){
            for(int j = 0; j<rows; j++){
                for(int k= 0;k<columns;k++){
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }
        for(int i = 0; i <block;i++){
            for(int j = 0; j<rows; j++){
                for(int k= 0;k<columns;k++){
                    System.out.print(arr[i][j][k]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
        sc.close();
    }
}
