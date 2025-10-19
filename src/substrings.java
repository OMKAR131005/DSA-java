public class substrings {
    public static void main(String[] args) {
        String str="abcabcbb";
        int length=0;
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<=str.length();j++){
                System.out.println( str.substring(i,j));
                String subString=str.substring(i,j);
                boolean unique=true;
                for(int k=0;k<subString.length();k++){
                    if(subString.indexOf(subString.charAt(k),k+1)!=-1){
                        unique=false;
                        break;
                    }
                }
                if(unique){
                    length=Math.max(length,subString.length());
                }
            }

        }
        System.out.println(length);
    }
}
