
import java.util.Scanner;
public class firstandoccurance {
    public static void main(String[] args) {
        Scanner  input=new Scanner(System.in);
        System.out.println("enter the size of array");
        int size=input.nextInt();
        System.out.println("enter the array element");
        int []array=new int[size];
        int i=0;
        while(i< array.length){
            System.out.println("enter the elemnt number"+(i+1));
            array[i]= input.nextInt();
            i++;
        }
        System.out.println("enter the element to find first and last occurance");
        int target= input.nextInt();

           int[]array2=occureance(array, target);
        System.out.println(array2[0]);
        System.out.println(array2[1]);

    }

    public static int[] occureance(int[] array,int target) {
        int start=0,end= array.length-1,mid ,first=-1,last=-1;
        int[]array2;
        while(start<=end){
            mid=(start+end)/2;
            if(array[mid]==target){
                first=mid;
                end=mid-1;
            }
            else if(array[mid]>target){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        start=0;end= array.length-1;
        while(start<=end){
            mid=(start+end)/2;
            if(array[mid]==target){
                last=mid;
                start=mid+1;
            }
            else if(array[mid]>target){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        array2= new int[]{first, last};
        return array2;
    }
}
