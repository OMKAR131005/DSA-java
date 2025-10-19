import java.util.Scanner;
public class binary_search {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter size of array");
        int size= input.nextInt();
        int[] array=new int[size];
        int i=0;
        while(i<array.length){
            System.out.println("enter element number"+(i+1));
            array[i]= input.nextInt();
            i++;
        }
        System.out.print("enter the number you want to search: ");
        int num= input.nextInt();
       boolean is_found=isfound(array,num);
       if(is_found){
           System.out.println("number found");
       }
       else{
           System.out.println("not found");
       }
    }

    public static boolean isfound(int []array,int num) {

        int start = 0;
        int end = array.length-1;
        while (start <= end) {

            int mid = (start + end) / 2;
            if (num ==array[mid]) {
                return true;
            } else if (num > array[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return false;
    }
}


