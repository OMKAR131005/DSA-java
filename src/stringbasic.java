import  java.util.*;
public class stringbasic {
    public static void main(String[] args) {
        char []arr=new char[10];
        String str="loves";
        System.out.println(str);
        String str1;
        Scanner input=new Scanner(System.in);
        str1=input.next();
        System.out.println(str1);
        System.out.println( str.charAt(2));
        System.out.println(str1.length());
        //indexO(f() and compareTo()
        //charAt()
        System.out.println(str1.indexOf('i'));
        System.out.println(str.compareTo(str1));
        System.out.println(str1.contains("love"));
        System.out.println(str1.startsWith("k"));
        System.out.println(str1.toLowerCase());
        System.out.println(str1.toUpperCase());
        System.out.println(str1.concat(str));

    }
}
