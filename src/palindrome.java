public class palindrome {
    public static void main(String[] args) {
        String str="mom";
        StringBuilder STR=new StringBuilder(str);

        String STR1=STR.reverse()+"";
        System.out.println(STR1);
        System.out.println(str.equals(STR1));
    }

}
