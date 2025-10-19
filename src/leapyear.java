import java.util.*;
public class leapyear {
    public static void main(String[] args) {
        Scanner INPUT=new Scanner(System.in);
        int year=INPUT.nextInt();
        LEAP_YEAR(year);
    }

    public static void LEAP_YEAR(int year) {
        if(year%4==0&&year%100!=0||year%400==0&&year%100==0){
            System.out.println("leap year");
        }
        else {
            System.out.println("not leap");
        }
    }
}
