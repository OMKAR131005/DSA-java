import java.util.Scanner;
public class sumtwo {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("entter the size of array");
        int size= input.nextInt();
        int i=0;
        int []array=new int[size];
        while(i<array.length){
            array[i]= input.nextInt();
            i++;
        }
        System.out.println("enter the target element");
        int target= input.nextInt();
        int[]array1=sumtwo_w(array,target);
        System.out.println(array1[0]);
        System.out.println(array1[1]);
    }

    public static int[] sumtwo_w(int[]array,int target) {
        int i=0;int j;int[]array1=new int[2];
        while(i<array.length){
            for(j=i+1;j<array.length;j++){
                if((array[i]+array[j])==target){
                   array1=new int []{i,j};
                }
            }
            i++;
        }


return array1;
    }
}
