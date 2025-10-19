
import  java.util.*;
public class INDEX {
    public static void main(String[] args) {
        Scanner intput=new Scanner(System.in);
        System.out.println("enter the size of array");
        int size= intput.nextInt();
        int[]array= new int[size];
        int i=0;
        System.out.println("enter array elemnt");
        while(i< array.length){
            System.out.println("enter element number"+(i+1));
            array[i]=intput.nextInt();
            i++;
        }
        System.out.println("enter the elment toseaech ");
        int target =intput.nextInt();
        System.out.println(index(array,target));

    }

    public static int index(int[]array,int target) {
        int start=0;int end= array.length-1;
        int mid;
        int index= array.length;
        while(start<=end){
            mid=(start+end)/2;
            if(array[mid]==target){
                index= mid;break;
            }
            else if(array[mid]>target){
                index=mid;
                end=mid-1;

            }
            else{
                start=mid+1;
            }
        }
        return index;
    }
}
