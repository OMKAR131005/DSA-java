public class digitsum {
    public static void main(String[] args) {
        int num=888;
        digi_sum(num);
    }

    public static void digi_sum(int num) {
        while(num>9){
            int rem,sum=0;
            while(num>0) {
                rem=num%10;
                sum=sum+rem;
                num=num/10;
              }
            num=sum;
            }
        System.out.println(num);
        }
    }

