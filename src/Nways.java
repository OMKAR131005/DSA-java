public class Nways {
    public static void main(String[] args) {
        int a=Nways(new int[]{1,6,5},7);
        System.out.println(a);

    }
  public static int  Nways(int[]arr,int target){
      int ans=0;
        if(target==0){
            return 1;
        }
        if(target<0){
            return 0;
        }
        for(int i=0;i<arr.length;i++){
          ans= ans+Nways(arr,target-arr[i]);
        }
        return ans;

  }
}
