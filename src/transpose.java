import java.util.Scanner;
public class transpose {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter number row ");
        int row= input.nextInt();
        System.out.println("enter the matrix element");
        int i=0;
        int matrix[][]=new int[row][row];
        while(i<matrix.length){
            System.out.println("enter the element number"+(i+1)+(i+1));

        }
    }
}
