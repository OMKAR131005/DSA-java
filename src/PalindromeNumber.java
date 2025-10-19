public class PalindromeNumber {
    public static void main(String[] args) {
        PalindromeNumber ans=new PalindromeNumber();
        System.out.println(ans.isPalindrome(122321));
    }
   String isPalindrome(int num){
          char[] array=String.valueOf(num).toCharArray();
          int []ans=Palindrome(array,0,array.length-1) ;
          if(ans[0]==ans[1]&&ans[0]==0){
              return "This is palindrome because "+num+"\nIs equal to its reverse "+num;
          }
          else {
              return "This is not palindrome because\nDigit at "+ (ans[0]+1) +" which is "+array[ans[0]]+"\nIs not equal to the digit at "+(ans[1]+1)+" which is "+array[ans[1]];
          }
    }
   int [] Palindrome(char[]num,int start,int end){
        int [] ans=new int[2];
        if(start==end){
            return ans;
        }
        if(num[start]!=num[end]){
         ans[0]=start;
         ans[1]=end;
         return ans;
        }
        return Palindrome(num,start+1,end-1);

   }

}
