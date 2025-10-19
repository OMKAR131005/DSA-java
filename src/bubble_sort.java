import java.util.Scanner;
public class bubble_sort {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter size array");
        int size= input.nextInt();
        int i=0;
        int []array=new int[size];
        while(i<array.length){
            array[i]= input.nextInt();
            i++;
        }
        bubblesort(array);

    }

    public static void bubblesort(int[]array) {
        for(int i= array.length;i>1;i--){
            for(int j=0;j<i;j++){
                if (array[j]>array[j+1]){
                    int temp=array[j+1];
                    array[j+1]=array[j];
                    array[j]=temp;

                }
            }
        }
        System.out.print("sorte array is:");
        int i=0;
        while(i<array.length){
            System.out.print(array[i]+"  ");
            i++;
        }


    }
}
