public class predictWinner {
    public static void main(String[] args) {
        predictWinner w=new predictWinner();
        int []arr=new int[6];
        System.out.println(  w.winner(4,1,arr,0,4));
    }
    public int winner(int n, int k, int[]group,int index,int peopleLeft){
        if(peopleLeft==1){
            while (group[index]!=0){
                index=(index+1)%n;
            }
            return index;
        }
        // kill give how steps to move to elimate next person
        int kill=(k-1)%peopleLeft;
        while(kill!=0){
            index=(index+1)%n;
            while(group[index]==1){
                index=(index+1)%n;
            }
            kill--;

        }
        group[index]=1;
        while(group[index]!=0){
            index=(index+1)%n;
        }
       return winner(n,k,group,index,peopleLeft-1);
    }
}
