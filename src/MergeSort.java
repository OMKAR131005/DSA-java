public class MergeSort {
    public static void main(String[] args) {
        MergeSort m=new MergeSort();
         int[]arr={9,8,7,6,5,4,3,2,1,0};
         int Start=0;
         int end=arr.length-1;
         m.mergesort(arr,Start,end);
        for(int i=0;i< arr.length;i++){
            System.out.println(arr[i]);
        }


    }
    protected void mergesort(int[]arr,int start,int end){
        if(start==end){
            return;
        }
        int mid=(start+end)/2;
        //left side
        mergesort(arr,start,mid);
        //rigth side
        mergesort(arr,mid+1,end);
         merge(arr,start,mid,end);

    }
    private void merge(int[]arr,int start,int mid,int end){
        int[] temp=new int[end-start+1];
        // comparing and merging two array
        int k=start;
        int s=mid+1;
        int i=0;
       while(k<=mid&&s<=end){
            if(arr[k]<=arr[s]){
                temp[i]=arr[k];
                k++;
                i++;
            }
           else{
               temp[i]=arr[s];
               s++;
               i++;
            }
       }
       while(k<=mid){
           temp[i]=arr[k];
           k++;
           i++;
       }
        while(s<=end){
            temp[i]=arr[s];
            s++;
            i++;
        }
        i=0;
      while(start<=end){
          arr[start]= temp[i];
          start++;
          i++;
      }
    }
}
