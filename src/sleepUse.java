public class sleepUse {
    public static void main(String[] args)throws Exception {
    String name="omkar";
    for(int i=0; i<name.length();i++){
        Thread.sleep(1000);
        System.out.print(name.charAt(i));
    }
    }
}
