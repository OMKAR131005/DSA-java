import java.util.*;
public class BINARY {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num= input.nextInt();
        decimal_to_binary(num);

    }

    public static void decimal_to_binary(int num ) {
        int binary=0;
        int copy =num;
        while(num>0){
            int rem=num%2;
            binary=binary*10+rem;
            num=num/2;

        }

        if(copy%2==0){
            binary=binary*10;
            System.out.println(binary);
        }
        else {
            System.out.println(binary);
        }
    }
}
