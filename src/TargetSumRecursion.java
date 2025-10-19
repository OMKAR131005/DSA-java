public class TargetSumRecursion {
    public static void main(String[] args) {
        TargetSumRecursion w=new TargetSumRecursion();
       boolean value= w.TargetSum(new int[]{2,3,1,3,4},2,0);
        System.out.println(value);
    }
    private boolean TargetSum(int[]arr,int Target,int i){
        if(Target==0){
            System.out.println("returning true");
            return true;

        }
        if(arr.length==i||Target<0){
            System.out.println("returning false");
            return false;
        }

        return (TargetSum(arr,Target,i+1)||TargetSum(arr,Target-arr[i],i+1));
    }
}
