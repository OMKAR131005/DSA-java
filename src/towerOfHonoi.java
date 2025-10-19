public class towerOfHonoi {
    public static void main(String[] args) {
        towerOfHonoi h=new towerOfHonoi();
        h.TOHcal(3,1,2,3);
    }
    public void TOHCal(int n ,int source,int help, int dest){
        if(n==1){
            System.out.printf("move disk %d from rod %d to %d \n",n,source,dest);
            return;
        }
        TOHCal(n-1,source,dest,help);
        System.out.printf("move disk %d from rod %d to %d\n",n,source,dest);
        TOHCal(n-1,help,source,dest);
    }
    public void TOHcal(int n , int source ,int help , int dest){
        if(n==1){
            System.out.printf("move disk %d from rod %d to rod %d\n",n,source,dest);
            return;
        }
        TOHcal(n-1,source,dest,help);
        System.out.printf("move disk %d from rod %d to rod %d\n",n,source,dest);
        TOHcal(n-1,help,source,dest);
    }
}
