
import java.util.Scanner;
public class bookallocation {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the sze of array");
        int size= input.nextInt();
        int i=0;
        int []array=new int[size];
        while(i< array.length){
            array[i]= input.nextInt();
            i++;
        }
        System.out.println("enter the number of student");
        int k= input.nextInt();
        System.out.println( minlarge(array,k));
    }

    public static int minlarge(int[]array,int k) {
        int start=maxi(array),mid,end=sum(array),index=sum(array);

        while(start<=end){
           int sum1=0,count=1;
            mid=(start+end)/2;
            for(int i=0;i< array.length;i++){
                sum1=sum1+array[i];
                if(sum1>mid){
                    count++;
                    sum1=array[i];
                }
            }
            if(count<=k){
                index=mid;
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return index;
    }

    public static int maxi(int[]arr) {
        int max=Integer.MIN_VALUE,i=0;
        while(i<arr.length){
            if(arr[i]>max){
                max=arr[i];
            }
            i++;
        }
        return max;
    }
    public static int sum(int[]arr) {
        int i=0,sum=0;
        while(i<arr.length){
                sum=sum+arr[i];
                i++;
        }
        return sum;
    }
}
