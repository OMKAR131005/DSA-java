public class targetSum {
    public static void main(String[] args) {
        System.out.println(TargetSumCount(new int[]{1,2,3,4,5,6,},12,0));
    }
    // this quetion is abouting repeating the single number many times to get ans
    public static int  TargetSumCount(int[]arr,int target,int i){
               if(target==0){
                   return 1;
               }
               if(i==arr.length||target<0){
                   return 0;
               }
               // first is Use to take one number multiple times and second is Use to take no number as the index is increases in it
        return TargetSumCount(arr,target-arr[i],i)+TargetSumCount(arr,target,i+1);
    }

}
