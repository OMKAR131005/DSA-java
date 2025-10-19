public class power {
    public static void main(String[] args) {
        power p = new power();
        System.out.println(p.power(0, 3));
    }

    public int power(int x, int n) {
        if (n == 0) {
            return 1;
        }
        return x*power(x,n-1);

    }
}
