import java.util.Scanner;
public class roate90$ {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the element for array");
        int[] []ARRAY=new int[4][4];
        int[] []ARRAY1=new int[4][4];

        for(int i=0;i<ARRAY.length;i++){
            for(int j=0;j<ARRAY[0].length;j++){
                ARRAY[i][j]=input.nextInt();

            }

        }
        for(int i=ARRAY.length-1;i>=0;i--){
            for(int j=0;j<ARRAY[i].length;j++){
              ARRAY1[j][i]=ARRAY[i][j];
            }
        }

        int i=0;
        int j=3;
        for(int k=0; k<4;k++){
            while(i<=j){
                int temp=ARRAY1[k][i];
                System.out.println(ARRAY1[k][i]);
                ARRAY1[k][i]=ARRAY1[k][j];
                ARRAY1[k][j]=temp;
                j--;
                i++;
            }
            i=0;
            j=3;

        }
        for(int p=0;p<ARRAY.length;p++){
            for(int m=0;m<4;m++){
                System.out.print(ARRAY1[p][m]+" ");

            }
            System.out.println();
        }


    }

}
