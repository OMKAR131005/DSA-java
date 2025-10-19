import java.util.Scanner;
public class peaklement{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int size;
        System.out.println("enter the srray ");
        size=input.nextInt();
        int[]array=new int[size];
        int i=0;
        while(i< array.length){
            System.out.println("enter element number"+(i+1));
            array[i]=input.nextInt();
            i++;
        }
        System.out.println("enter the target element to search");
        int target=input.nextInt();
        System.out.println(find_peak_elemnt(array,target));
    }

    public static int find_peak_elemnt(int[]array,int target) {
        int start=0;int end= array.length-1;int mid;int index=-1;
        while(start<=end){
            mid=(start+end)/2;
            if(array[mid]==target){
               index= mid;
               break;
            }

            else if(array[mid]>=array[0]){
                if(array[mid]>target&&target>=array[end]){
                    end=mid-1;
            }
            else{
                start=mid+1;

            }
            }
            else if(array[0]>array[mid]){
                if(array[start]<target&&target<array[end]){
                start=mid+1;
            }
                else{
                    end=mid-1;
                }
            }
        }

               return index;
    }
}
