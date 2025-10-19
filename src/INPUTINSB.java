import java.sql.SQLOutput;
import java.util.*;
public class INPUTINSB {
    public static void main(String[] args) {
        Scanner INPUT=new Scanner(System.in);
        String STR="physics";
        StringBuilder sb=new StringBuilder(INPUT.nextLine());
        System.out.println(sb);
        //PHYsics
        for(int i=0;i<sb.length();i++){
            //checking
            char ch= sb.charAt(i);
            System.out.println(i);
            if(ch==' '){
                continue;
            }
            int ascii=(int)ch;
            boolean flag=true; // capital initially;
            if(ascii>=97){
                flag=false;
            }
            System.out.println(i);
            if(flag){
                ascii+=32;
                char dh=(char)ascii;
                sb.setCharAt(i,dh);
            }
            else{
                ascii-=32;
                char dh=(char)ascii;
                sb.setCharAt(i,dh);
               // physics
              //  STR=STR.substring(0,i)+dh+STR.substring(i+1);
            }
        }
        System.out.println(sb);
        System.out.println(STR);
    }
}
