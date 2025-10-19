import java.util.Scanner;
public class rotate90 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int [][] arr=new int[4][4];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
              arr[i][j]=input.nextInt();
            }
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=arr[j][j];
            }
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }
}
