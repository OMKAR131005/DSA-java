public class PerfectSum {
    public static void main(String[] args) {
        PerfectSum ww=new PerfectSum();
        System.out.println(ww.PerfectSum(new int[]{0,0,0,5},0,0));
    }
    private int PerfectSum(int[]arr,int i,int target){
        // these are good when dealing with only positive number but for non negative numbers it not working
//        if(target==0){
//            return 1;
//        }
//        if(target<0||i==arr.length){
//            return 0;
//        }
        if(i==arr.length){
            if(target==0){
                return 1;
            }
            else{
                return 0;
            }
        }
        return PerfectSum(arr,i+1,target)+PerfectSum(arr,i+1,target-arr[i]);
    }
}
