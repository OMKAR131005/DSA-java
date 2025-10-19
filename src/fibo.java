public class fibo {
    static  int n1=2;
    static int n2=4;
    static int n3=n1+n2;
    public static void main(String[] args) {
        fibo(6);
    }
    public static void fibo(int n){
        if(n==0){
            return;
        }
        System.out.println(n1);
        n1=n2;
        n2=n3;
        n3=n2+n1;
        fibo(n-1);

    }
}
