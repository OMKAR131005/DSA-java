
    public class IT2023bit053 {
        public static void main(String[] args) {
            System.out.println(isPalindrome(121));
            System.out.println(numberOfPalindromicString("abababab"));
            System.out.println(sumOfDigitExpression(12345));
        }

        public static int numberOfPalindromicString(String num){
            return Substring(num,0);
        }
        public static String isPalindrome(int num){
            char[] array=String.valueOf(num).toCharArray();
            int []ans=getIndex(array,0,array.length-1) ;
            if(ans[0]==ans[1]&&ans[0]==0){
                return "This is palindrome because "+num+"Is equal to its reverse "+num;
            }
            else {
                return "This is not palindrome becauseDigit at "+ (ans[0]+1) +" which is "+array[ans[0]]+"Is not equal to the digit at "+(ans[1]+1)+" which is "+array[ans[1]];
            }
        }
        public static StringBuilder sumOfDigitExpression(int number){
            StringBuilder ans=sumDig(number);
            ans.deleteCharAt(ans.length()-1);
            ans.append("=").append(sumOfN(number));
            return  ans;
        }
        // helper for palindrome
        static int [] getIndex(char[]num,int start,int end){
            int [] ans=new int[2];
            if(start==end){
                return ans;
            }
            if(num[start]!=num[end]){
                ans[0]=start;
                ans[1]=end;
                return ans;
            }
            return getIndex(num,start+1,end-1);

        }

        static StringBuilder sumDig(int number){
            StringBuilder ans=new StringBuilder();
            if(number==0){

                return ans;
            }
            return sumDig(number/10).append(number%10).append("+");
        }

        static int sumOfN (int number){
            if(number==0){
                return 0;
            }
            return number%10+sumOfN(number/10);
        }

        static boolean Palindrome(String num){
            StringBuilder ans2=new StringBuilder(String.valueOf(num));
            return num.contentEquals(ans2.reverse());
        }

        static int Substring(String num,int count){
            int start=0;
            if(start==num.length()-1){
                return count;
            }
            if(Palindrome(num)){
                count++;
            }
            int length=num.length()-1;
            num=num.substring(0,length);
            return Substring(num.substring(0,length),count);

        }



    }


