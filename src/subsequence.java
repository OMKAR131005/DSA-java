import java.util.ArrayList;
import java.util.List;

public class subsequence {
    public static void main(String[] args) {
        subsequence S=new subsequence();
        System.out.println(S.returning());

    }
    private void subset(int []arr,int start,int end,ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> temp) {
        if (start == end) {
//            ans.add((temp));
           ans.add(new ArrayList<>(temp));
             return;
        }
        // for no to be select
        subset(arr, start + 1, end, ans, temp);
        // for yes to be select
        temp.add(arr[start]);
        subset(arr, start + 1, end, ans, temp);
        temp.removeLast();
    }
    public static void print2DList(ArrayList<ArrayList<Integer>> twoDList) {
        for (ArrayList<Integer> row : twoDList) {
            for (Integer element : row) {
                System.out.print(element + " ");
            }
            System.out.println();
        }

    }
    private List returning(){
        int[]nums={1,2,3};
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        ArrayList<Integer> temp=new ArrayList<>();
        subsequence S=new subsequence();
        S.subset(nums,0, nums.length,ans,temp);

      return ans;
    }
}
