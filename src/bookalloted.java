import java.util.Scanner;
public class bookalloted {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the size of array");
        int size= input.nextInt();
        System.out.println("enter the array element element ");
        int i=0;
        int []array=new int[size];
        while(i< array.length){
            array[i]= input.nextInt();
            i++;
        }
        System.out.println("enter the value55 of k");
        int k= input.nextInt();
        System.out.println(largemin(array,k));
    }

    public static int largemin(int[] array,int k) {
        int start=max(array),end=sumy(array),mid,index=sumy(array);
        while(start<=end){
            int count=1,avgsum=0;
            mid=(start+end)/2;
            for(int i=0;i<array.length;i++){
                avgsum=avgsum+array[i];
                if(avgsum>mid){
                    count++;
                    avgsum=array[i];
                }
            }
            if(count<=k){
                index=mid;
                end=mid-1;
            }
            else {
                start=mid+1;
            }
        }
        return index;

    }

    public static int max(int [] array) {
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i< array.length;i++){
            if(maxi<array[i]){
                maxi=array[i];
            }
        }
        return maxi;
    }
    public static int sumy(int [] array) {
        int sum=0;
        for(int i=0;i< array.length;i++){
           sum=sum+array[i];
        }
        return sum;
    }
}
