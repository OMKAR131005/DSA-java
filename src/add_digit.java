import java.util.*;
public class add_digit {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num= input.nextInt();
        digisum(num);
    }

    public static void digisum(int num) {
        int sum=0;

        while(num>0){
            int rem=num%10;
            sum=sum+rem;
            num=num/10;


        }
       // System.out.println("sum 1 is:"+sum);

        if(sum>9){
            digisum(sum);
            }



        System.out.println(sum);

    }
}
