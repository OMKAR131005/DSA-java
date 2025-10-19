import java.util.Scanner;

public class binary_2d {
    public static void main(String[] args) {

                Scanner input=new Scanner(System.in);
                System.out.println("enter the size of row and col");
                int row= input.nextInt();
                int col= input.nextInt();
                int [][]arr=new int [row][col];
                for(int i=0;i<arr.length;i++){
                    for(int j=0;j<arr[i].length;j++){
                        arr[i][j]= input.nextInt();
                    }
                }
                System.out.println("enter the element the to search");
                int target= input.nextInt();
                int start=0,end=(col*row)-1,mid;
                while(start<=end){
                    mid=(start+end)/2;
                    int coli=mid%col;
                    int rowj=mid/col;
                    if(arr[rowj][coli]==target){
                        System.out.println("found");
                        return;
                    } else if (arr[rowj][coli]>target) {
                        end=mid-1;
                    }
                    else{
                        start=mid+1;
                    }

                }
        System.out.println("not found");
    }
}
