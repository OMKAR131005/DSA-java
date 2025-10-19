public class equalfunction {
    public static void main(String[] args) {
        String str1="omkar";
        String str2="omkar";
        System.out.println(str1==str2);
        String str3=new String("omkar");
        System.out.println(str1==str3);
        System.out.println(str1.equals(str3));
    }
}
