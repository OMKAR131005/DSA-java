public class assignmentP {
    public static int SubstringCount(String num){
        return Substring(num,0);
    }
    public static String isPalindrome(int num){
        char[] arr=String.valueOf(num).toCharArray();
        int []ans=palindrome(arr,0,arr.length-1) ;
        if(ans[0]==ans[1]&&ans[0]==0){
            return "This is palindrome because "+num+"\nIs equal to its reverse "+num;
        }
        else {
            return "This is not palindrome because\nDigit at "+ (ans[0]+1) +" which is "+arr[ans[0]]+"\nIs not equal to the digit at "+(ans[1]+1)+" which is "+arr[ans[1]];
        }
    }
    public static StringBuilder sumOfDigits(int number){
        StringBuilder ans=sumOfDigit(number);
        ans.deleteCharAt(ans.length()-1);
        ans.append("=").append(sum(number));
        return  ans;
    }
    // helper for palindrome
    static int [] palindrome(char[]num,int start,int end){
        int [] ans=new int[2];
        if(start==end){
            return ans;
        }
        if(num[start]!=num[end]){
            ans[0]=start;
            ans[1]=end;
            return ans;
        }
        return palindrome(num,start+1,end-1);

    }
    // helper for sumOfDigits
    static StringBuilder sumOfDigit(int number){
        StringBuilder ans=new StringBuilder();
        if(number==0){

            return ans;
        }
        return sumOfDigit(number/10).append(number%10).append("+");
    }
    // helper for sumOfDigits
    static int sum (int number){
        if(number==0){
            return 0;
        }
        return number%10+sum(number/10);
    }
    // helper for  SubStringCount
    static boolean isPalindrome(String num){
        StringBuilder ans2=new StringBuilder(String.valueOf(num));
        return num.contentEquals(ans2.reverse());
    }
    // helper for SubstringCount
    static int Substring(String num,int count){
        int start=0;
        if(start==num.length()-1){
            return count;
        }
        if(isPalindrome(num)){
            System.out.println(num);
            count++;
        }
        int length=num.length()-1;
        num=num.substring(0,length);
        return Substring(num.substring(0,length),count);

    }
}
