import java.util.*;
public class numberofpaliinsubstring {
    public static void main(String[] args) {
        System.out.println("enter the string to check is it palindrome or not");
        Scanner input=new Scanner(System.in) ;
        String STR= input.nextLine();
        String SRE;
        int start=0,end=STR.length()-1;
        while(start<end){
            if(STR.charAt(start)!=STR.charAt(end)){
                System.out.println("not palindrome");
                return;
            }

            else{
                System.out.println("palindrome");
            }
            start++;
            end--;

        }

    }
}
