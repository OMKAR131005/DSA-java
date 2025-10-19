import java.util.Scanner;
public class insertion_sort {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int size= input.nextInt();
        System.out.println("enter the size of array");
        int i=0;
        int []array=new int[size];
        while(i<array.length){
            array[i]= input.nextInt();
            i++;
        }
        insersion_sort(array);
    }

    public static void insersion_sort(int[]array) {
      for(int i=1;i< array.length;i++){
          for(int j=1;j>0;j--){
              if(array[j]>array[j+1]){
                  int temp=array[j+1];
                  array[j+1]=array[j];
                  array[j]=temp;
              }
          }
      }
      int i=0;
        System.out.println("sorted array is :");
      while(i< array.length){
          System.out.print(array[i]+" ");
          i++;
      }
    }
}
