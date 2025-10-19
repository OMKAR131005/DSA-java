public class dsaq {
    public static void main(String[] args) {
        int []low =new int [26];
        int[]upp=new int [26];
        String name="abccccdd";
        for(int i=0;i<26;i++){
            low[i]=0;
            upp[i]=0;

        }
        for(int i=0;i<name.length();i++){
            if(name.charAt(i)>='a'){
                int index=(name.charAt(i)-'a');
                low[index]++;
            }
            else{
                int index=(name.charAt(i)-'A');
                upp[index]++;
            }
        }
        int count=0; int odd=0;
        for(int i=0;i<26;i++){
            if(low[i]%2==0){
                count=count+low[i];
            }
            else{
                count=count+(low[i]-1);
                odd=1;
            }
            if(upp[i]%2==0){
                count=count+upp[i];
            }
            else{
                count=count+(upp[i]-1);
                odd=1;
            }

        }
        System.out.println(odd+count);
    }
}
