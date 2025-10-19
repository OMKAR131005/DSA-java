import java.util.*;
public class squareroot {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num= input.nextInt();
        squar_eroot(num);

    }

    public static void squar_eroot(int num) {
        double i=1;
        while(i<num) {

        if(num>=Math.pow(i,2)&&num<Math.pow(i+1,2)){
            System.out.println(i  +"  is square root");
            return;
        }
        i=i+1;
        }

    }
}
