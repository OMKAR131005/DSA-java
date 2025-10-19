public class OneSidedpattern {

    public static void main(String[] args) {
        OneSidedpattern p=new OneSidedpattern();
        p.patternPrint(6,1);
    }
    public void space(int n){
        if(n==0){
            return;
        }
        System.out.print(" ");
        space(n-1);
    }
    public void starplus(int n){
        if(n==0){
            return;
        }
        if(n%2!=0){
            System.out.print("+");
        }
        else{
            System.out.print("*");
        }
        starplus(n-1);
    }
    void patternPrint(int n, int current){
        if(current>n){
            return;
        }
        space(n-current);
        starplus(current);
        System.out.println();
        patternPrint(n,current+1);


    }
}
