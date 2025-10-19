public class repeating_miss {
    public static void main(String[] args) {
        int []arr={4,3,2,1,2,7,6};
        int count;
        int miss=0;
        int repeat=-1;
        for(int i=1;i<=7;i++){
            count=0;
            for(int j=0;j<7;j++){
                if(arr[j]==i){
                    count++;
                }
            }
            if(count==0){
                miss=i;
            }
            if(count==2){
                repeat=i;

            }
        }
        System.out.println(miss);
        System.out.println(repeat);

    }
}
