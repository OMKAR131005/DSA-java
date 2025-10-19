public class pyramid {
     public static void main(String[] args) {
        pyramid n=new pyramid();
        n.printpattern(4,1);
     }
     public void space(int n){
          if(n==0){
               return;
          }
          System.out.print(" ");
          space(n-1);
     }
     public void starOrplus(int n){
          if(n==0){
               return;
          }
          if(n%2!=0){
               System.out.print("*");
          }
          else{
               System.out.print("+");
          }
          starOrplus(n-1);
     }
     public void printpattern(int n,int current){
          if(current>n){
               return;
          }
          space(n-current);
          starOrplus(2*current-1);
          System.out.println();
          printpattern(n,current+1);
     }
}
