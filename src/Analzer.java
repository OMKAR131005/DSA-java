public class Analzer {
    public static void main(String[] args) {
        System.out.println(lengthCount("omkar gawande 12@123"));
        System.out.println(numberOfline("\n\t\s"));
        System.out.println(numberOfWord("Lorem ipsum dolor sit amet, consectetur adipisicing elit. Dolore incidunt perferendis quidem. Ab dolores esse excepturi, facilis hic impedit nisi qui.."));
        System.out.println(numberOftabs("omkar\tomakr\tpmk\t"));
        System.out.println(numberOfspace("          "));
        System.out.println(CountCharcter("omkaraaaaa",'a'));

    }
    public static int lengthCount(String Str){
        return Str.length();
    }
    public static int numberOfline(String str){
        return str.split("[\\n]").length-1;
    }
    public static int numberOftabs(String str){
        return str.split("[\\t]").length;
    }
    public static int numberOfWord(String str){
        return str.split("[\\s+}]").length;
    }
    public static  int numberOfspace(String str){
        int count=0;
        for(int i=0; i<str.length();i++){
        if(str.charAt(i)==' '){
            count++;
        }
        }
        return  count;
    }
    public static  int CountCharcter(String str, char c){
        int count=0;
        for(int i=0; i<str.length();i++){
            if(str.charAt(i)==c){
                count++;
            }
        }
        return  count;
    }
    public static  int CountWords(String str, String c){
        int count=0;
        String []arr=str.split("[\\s]");
        for(int i=0; i< arr.length;i++){
            if(arr[i].equals(c)){
                count++;
            }
        }
        return  count;
    }

}
