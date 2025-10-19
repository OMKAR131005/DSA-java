public class rotaingarraysearch {
    public static void main(String[] args) {
        int[]arr={5,1,3};
        int target=5;
        int start=0;
        int end=arr.length-1;
        int mid;
      int index=-1;
        while(start<=end){
            mid=(start+end)/2;
            if(target==arr[mid]){
                index=mid;
                break;
            }
            else if(arr[mid]>=arr[start]){
                if(arr[start]<target&&arr[mid]>=target){
                    end=mid-1;
                }
                else {
                    start=mid+1;
                }
            }
            else {
                if(arr[start]>target&&arr[mid]<=target){
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
        }
        System.out.println(index);
    }
}
