public class trapping_water {
    public static void main(String[] args) {
        int []arr={4,2,0,3,2,5};
        int maxi=arr[0],index=0;
        for(int i=1;i< arr.length;i++){
            if(arr[i]>maxi){
                maxi=arr[i];
                index=i;
            }
        }
        int leftmax=0,rigthmax=0,water=0;
        for(int i=0;i<index;i++){
            if(leftmax>arr[i]){
                water=water+(leftmax-arr[i]);

            }
            if(leftmax<arr[i]){
                leftmax=arr[i];
            }
        }
        for(int i= arr.length-1;i>index;i--){
            if(rigthmax>arr[i]){
                water=water+(rigthmax-arr[i]);
            }
            if(rigthmax<arr[i]){
                rigthmax=arr[i];
            }
        }
        System.out.println(water);
    }
}
