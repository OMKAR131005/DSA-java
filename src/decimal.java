import java.util.*;
public class decimal {
    public static void main(String[] args) {
        int num=1000;
        binary_to_decimal(num);
        ArrayList<Integer>arr=new ArrayList<>();


    }

    public static void binary_to_decimal(int num) {
        int i=0; int decimal=0;int sum=0;
        while(num>0) {
            int rem = num % 10;

          sum= (int)Math.pow(2,i)*rem;
          decimal=sum+decimal;
          i++;
            num = num / 10;

        }
        System.out.println(decimal);
    }
}
