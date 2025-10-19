public class SubsequenceSum {
    public static void main(String[] args) {
        int []arr={3,4,5};
        int sum=0;
        SubsequenceSum w=new SubsequenceSum();
       w.subSetSum(sum,0,3,arr);
    }
    private void subSetSum(int sum,int i,int n,int[]arr){
        if(i==n){
            System.out.println(sum);
            return;
        }
        // if not  added sum
        subSetSum(sum,i+1,n,arr);
        // if added to sum
        subSetSum(sum+arr[i],i+1,n,arr);
    }
}
