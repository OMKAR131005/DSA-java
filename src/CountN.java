import java.util.ArrayList;

public class CountN {
    public static void main(String[] args) {
        ArrayList<String>ans=new ArrayList<>();
        String value="";
        CountN1(ans,0,0,2,value);
        System.out.println(ans.reversed());


    }
    public static void CountN1(ArrayList<String>ans,int count0s,int count1s,int n,String value){
          if(n==0){
              ans.add(new String(value));
              return;
          }
          if(count0s<count1s){
              value+="0";
              CountN1(ans,count0s+1,count1s,n-1,value);
              value=value.substring(0,value.length()-1);
          }
          value+="1";
        CountN1(ans,count0s,count1s+1,n-1,value);
        value=value.substring(0,value.length()-1);
     }
}
