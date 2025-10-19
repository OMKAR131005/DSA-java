public class Que3 {
    public static void main(String[] args) {
        int[]arr={1,2,3,4,5,5,4,3,2,1};
        String  name="omkara";
        StringBuilder nam =new StringBuilder("omkar");
        MergeSort p=new MergeSort();
//        p.mergesort(arr,0,arr.length-1);
        Que3 M=new Que3();
//       M. printA(arr,0);
//        M. printB(arr,0);
//        M.printBo(arr,0, arr.length);
        System.out.println(M.printsum(arr,0, arr.length-1));
        System.out.println(M.minimum(arr,0));
        System.out.println(M.palindrome(name,0, name.length()-1));
        System.out.println(M.reverse(nam,0,nam.length()-1));
        System.out.println(M.countvowel(name,0,name.length()));
        System.out.println(M.lowtoupp(nam,0,nam.length()));

    }
    private void printA(int []arr,int i){

        if(i==arr.length){
            return;
        }
        printA(arr,i+1);

        System.out.println(arr[i]);

    }
    private void printB(int []arr,int i){

        if(i==arr.length){
            return;
        }


        System.out.println(arr[i]);
        printB(arr,i+1);

    }
    private void printBo(int []arr,int i,int n){

        if(i==n){
            return;
        }
        System.out.println(arr[n-1]);
        printBo(arr,i,n-1);

    }
    private int printsum(int []arr,int i,int n){
        if(i== n){
            return arr[0];
        }
        return arr[n]+printsum(arr,i,n-1);

    }
    private int minimum(int []arr,int i){
        if(i== arr.length){
            return arr[i-1];
        }
       return Math.max(arr[i],minimum(arr,i+1));

    }
    private boolean palindrome(String name ,int start,int end){
        if(start>=end){
            return true;
        }
        if(name.charAt(start)!=name.charAt(end)){
            return false;
        }
        boolean b=palindrome(name,start+1,end-1);
        return b;
    }
    private String reverse(StringBuilder name ,int start,int end){
        if(start>=end){
            return name.toString();
        }
        char c=name.charAt(start);
        name.setCharAt(start,name.charAt(end));
        name.setCharAt(end,c);

       return reverse(name,start+1,end-1);

    }
   protected int  countvowel(String name ,int start, int end){


            if(start==end){
                return 0;

            }
       char c=name.charAt(start);
        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
           return 1+countvowel(name,start+1,end);
        }

        return countvowel(name,start+1,end);
    }
    private String lowtoupp(StringBuilder name,int start, int end){
        if(start==end){
            return name.toString();
        }
        char c =(char)(name.charAt(start)-32);
        name.setCharAt(start,c);
        return   lowtoupp(name,start+1,end);

    }

}
