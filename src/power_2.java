public class power_2 {
    public static void main(String[] args) {
        if (pow_2(64)) {
            System.out.println("it is power");
        }
        else {
            System.out.println("not power");
        }
    }

    public static boolean pow_2(int num) {
        while(num>1){
            if(num%2==1){
                return false;
            }
            num=num/2;
        }
        return true;

    }
}
