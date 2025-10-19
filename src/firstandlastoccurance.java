import  java.util.Scanner;
public class firstandlastoccurance {
    public static void main(String[] args) {
Scanner input=new Scanner(System.in);
        System.out.println("enter size of array");
int size= input.nextInt();
int []array=new int[size];
int i=0;
while(i< array.length){
    array[i]= input.nextInt();
    i++;
}
        System.out.println("enter the number to find its first and last occurance");
int target= input.nextInt();

occurance(array,target);
    }

    public static void  occurance(int []array,int target) {
        int start=0,end= array.length;int mid;int first=-1;int last=-1;
        while(start<end){
            mid=(start+end)/2;
            if(array[mid]==target){
                first=mid;
                end=mid-1;
                break;
            } else if (target>array[mid]) {
                start=mid+1;

            }
            else {
                end=mid-1;
            }
        }

        start=0;
        end= array.length;
        while(start<end){
            mid=(start+end)/2;
            if(array[mid]==target){
                last=mid;
                start=mid+1;
            } else if (target>array[mid]) {
                start=mid+1;

            }
            else {
                end=mid-1;
            }
        }

        System.out.println(first);
        System.out.println(last);
//        return new int[]{start,last};
    }
}
