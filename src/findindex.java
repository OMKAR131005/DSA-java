

import  java.util.Scanner ;
public class findindex {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter size of element ");
        int size= input.nextInt();
        int i=0;
        int []array=new int[size];
        while(i<array.length){
            array[i]= input.nextInt();
            i++;
        }
        System.out.println("enter element of which you want find index");
        int target= input.nextInt();
       FindIndex(array,target);
    }

    public static void FindIndex(int[] array,int target) {
        int start=0,end=array.length;int index= array.length;int mid;
        while(start<=end){
             mid=(end+start)/2;
            if(array[mid]==target){
                System.out.println("found at index:"+mid);


            }
            else if(target>array[mid]){
                start=mid+1;
            }
            else{
                index=mid;
                end=mid-1;
         }
      }
        System.out.println(index);
    }
}
