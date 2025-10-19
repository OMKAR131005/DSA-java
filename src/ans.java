import java.util.Arrays;

public class ans {
     static int counter=0;
    public static void main(String[] args) {
      int n=10;

      boolean []isPresent=new boolean[n];
        Arrays.fill(isPresent,true);
       int [][]arr= ansGen(10,isPresent);

        for(int i=0;i<arr.length;i++) {
            for (int j = 0; j < arr.length; j++) {

                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean isAvl(boolean[]isPrensent,int num) {
        counter++;
        System.out.println(counter+" return from isAvl:  "+isPrensent[num-1]);
        return isPrensent[num-1];
    }
    public static int[][] ansGen(int size,boolean []isPresent){
        int [][]ans=new int[size][size];
        for(int i=0;i<ans.length;i++){
            for(int j=0; j<ans.length;j++){
                for(int k=0;k<size;k++) {
                    if (isAvl(isPresent, k+ 1) && checkVer(ans, i, j,k+ 1) && checkHor(ans, j, k+ 1, i)) {
                        ans[i][j] = k + 1;
                        isPresent[k] = false;
                        break;
                    }
                }
            }
            Arrays.fill(isPresent,true);
        }
       return ans;
    }

    public static boolean checkVer(int[][] ans, int row, int col,int num) {
        for (int i = 0; i < row; i++) {
            if (ans[i][col] == num) {
                counter++;
                System.out.println(counter+" return from checkVer: false ");
                return false;
            }
        }
        counter++;
        System.out.println(counter+" return from checkVer: true");
        return true;

    }
    public static boolean checkHor(int[][] ans, int col, int num,int row) {
        for (int j = 0; j < col; j++) {
            if (ans[row][j] == num) {
                counter ++;
                System.out.println(counter+" return from checkHor: false ");
                return false;
            }
        }
        counter++;
        System.out.println(counter+" return from checkHor: true ");
        return true;
    }



}
