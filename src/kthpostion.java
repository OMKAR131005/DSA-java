import java.util.Scanner;
public class kthpostion {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the size of array");
        int size= input.nextInt();
        int[]array=new int[size];
        int i=0;
        while(i< array.length){
            System.out.println("enter the elment number"+(i+1));
            array[i]= input.nextInt();
            i++;
        }
        System.out.println("enter value of k");
        int k=input.nextInt();
        System.out.println(kthelement(array,k));
    }

    public static int kthelement(int[] array,int k) {
        int[]arr=new int[array.length];
        int i=0,index=1;
        while(i< arr.length){
            arr[i]=array[i]-(i+1);
            i++;
        }
        int mid,end= array.length-1,start=0;
        while(start<=end){
            mid=(start+end)/2;
            if(arr[mid]>=k){
                index=mid;
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return index+k;
    }
}
