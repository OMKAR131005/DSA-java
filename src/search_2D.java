import java.util.Scanner;
public class search_2D {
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
        for(int i=0;i<arr.length;i++){
            int start=0, end=col-1,mid;
            while(start<=end){
                mid=start+end;
                if(arr[i][mid]==target){
                    System.out.println("found");
                    //break;
                    return;
                } else if (arr[i][mid]>target) {
                    end=mid-1;

                }
                else{
                    start=mid+1;
                }
            }

        }
        System.out.println("not found");
    }
}
