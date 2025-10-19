public class StringPool {
    public static void main(String[] args) {
        String a2 = new String("b");
        String a3 = a2.intern();
        System.out.println("a"==a3);


    }

}
