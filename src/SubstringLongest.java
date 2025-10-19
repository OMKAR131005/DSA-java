import java.util.*;
public class SubstringLongest {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        String Str = input.next();
        boolean [] visited=new boolean[256];
        int first=0; int second=0;
         int length=0;
        for(first=0; first<Str.length();first++){
            while(visited[Str.charAt(first)]){
                visited[Str.charAt(second)]=false;
                second++;
            }
            length=Math.max(length,first-second+1);
            visited [Str.charAt(first)]=true;


        }
        System.out.println(length);

    }
}
