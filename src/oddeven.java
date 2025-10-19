public class oddeven {
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        oddeven w=new oddeven();
        System.out.println(  w.oddevenn(arr,0));
    }
    private int oddevenn(int arr[],int i){
        if(arr.length==i){
            return 0;
        }
        if(arr[i]%2==0){
            return 1+oddevenn(arr,i+1);
        }
        return  oddevenn(arr,i+1);
    }
}
