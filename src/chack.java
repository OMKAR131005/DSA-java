public class chack {
    public static void main(String[] args) {
        int arr[]={1,1,1};int i=0;
        int k=2;int index=-1;
        while(k>0){

            for(i=0;i< arr.length;i++){
                index=i;
                k=k-arr[i];
                if(k<=0){

                    index=index+1;
                    System.out.println();
                    break;

                }

            }

        }
       // System.out.println(index);
     if(index== arr.length-1){
           index=0;

        }
//        else{
//            index=index+1;
//        }
        System.out.println(index);
    }
}
