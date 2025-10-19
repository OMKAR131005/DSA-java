import java.util.Scanner;
public class reverse_integer {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num= input.nextInt();
reverse_int(num);
    }

   public static void reverse_int(int num) {
//        if(num!0){
//            num=-num;
//        }

        int rev=0;
        while(num!=0) {

            int rem =num%10;
             rev=rev*10+rem;
            num=num/10;
            if (num > Integer.MAX_VALUE || num < Integer.MIN_VALUE) {
                return;
            }

        }
//        if(num>0){
//        System.out.println(rev);}
//        else{
            System.out.println(rev);
   //     }

    }
}
