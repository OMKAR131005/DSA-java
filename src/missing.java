public class missing {
    public static void main(String[] args) {
        int []arr={};int variable;
        int miss=0; int repeat=0;
        for(int i=0;i< arr.length;i++){
            variable=(arr[i]% (arr.length+1));
            arr[variable]=arr[variable]+arr.length+1;
        }
        for(int i=0;i< arr.length;i++ ){
            if(arr[i]/ (arr.length+1)==2){
                repeat=i+1;
            }
            if(arr[i]/ (arr.length+1)==0){
                miss=i+1;
            }
        }
        System.out.println(repeat);
        System.out.println(miss);
    }
}
