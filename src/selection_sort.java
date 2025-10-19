import java.util.Scanner;
public class selection_sort {
    public static void main(String[] args) {
       Scanner input= new Scanner(System.in);
        System.out.println("enter size of array ");
        int size= input.nextInt();
       int []array=new int[size];
       int i=0;
       while(i<array.length){
           array[i]= input.nextInt();
           i++;
       }
       selection(array);
    }

    public static void selection(int [] array) {
        for(int i=0;i< array.length;i++){
            for(int j=i+1;j< array.length;j++){
                if(array[i]>array[j]){
                    int temp=array[i];
                    array[i]=array[j];
                    array[j]=temp;
                }
            }
        }
        int i=0;
        System.out.println("sorted array:");
        while(i< array.length){
            System.out.print(array[i]+" ");
            i++;


        }
    }
}
