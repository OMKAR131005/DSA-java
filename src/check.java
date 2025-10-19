public class check {
    public static void main(String[] args) {
        String name="\n" +
                "    public class IT2023bit053 {\n" +
                "        public static void main(String[] args) {\n" +
                "            System.out.println(isPalindrome(121));\n" +
                "            System.out.println(numberOfPalindromicString(\"abababab\"));\n" +
                "            System.out.println(sumOfDigitExpression(12345));\n" +
                "        }\n" +
                "\n" +
                "        public static int numberOfPalindromicString(String num){\n" +
                "            return Substring(num,0);\n" +
                "        }\n" +
                "        public static String isPalindrome(int num){\n" +
                "            char[] array=String.valueOf(num).toCharArray();\n" +
                "            int []ans=getIndex(array,0,array.length-1) ;\n" +
                "            if(ans[0]==ans[1]&&ans[0]==0){\n" +
                "                return \"This is palindrome because \"+num+\"Is equal to its reverse \"+num;\n" +
                "            }\n" +
                "            else {\n" +
                "                return \"This is not palindrome becauseDigit at \"+ (ans[0]+1) +\" which is \"+array[ans[0]]+\"Is not equal to the digit at \"+(ans[1]+1)+\" which is \"+array[ans[1]];\n" +
                "            }\n" +
                "        }\n" +
                "        public static StringBuilder sumOfDigitExpression(int number){\n" +
                "            StringBuilder ans=sumDig(number);\n" +
                "            ans.deleteCharAt(ans.length()-1);\n" +
                "            ans.append(\"=\").append(sumOfN(number));\n" +
                "            return  ans;\n" +
                "        }\n" +
                "        // helper for palindrome\n" +
                "        static int [] getIndex(char[]num,int start,int end){\n" +
                "            int [] ans=new int[2];\n" +
                "            if(start==end){\n" +
                "                return ans;\n" +
                "            }\n" +
                "            if(num[start]!=num[end]){\n" +
                "                ans[0]=start;\n" +
                "                ans[1]=end;\n" +
                "                return ans;\n" +
                "            }\n" +
                "            return getIndex(num,start+1,end-1);\n" +
                "\n" +
                "        }\n" +
                "\n" +
                "        static StringBuilder sumDig(int number){\n" +
                "            StringBuilder ans=new StringBuilder();\n" +
                "            if(number==0){\n" +
                "\n" +
                "                return ans;\n" +
                "            }\n" +
                "            return sumDig(number/10).append(number%10).append(\"+\");\n" +
                "        }\n" +
                "\n" +
                "        static int sumOfN (int number){\n" +
                "            if(number==0){\n" +
                "                return 0;\n" +
                "            }\n" +
                "            return number%10+sumOfN(number/10);\n" +
                "        }\n" +
                "\n" +
                "        static boolean Palindrome(String num){\n" +
                "            StringBuilder ans2=new StringBuilder(String.valueOf(num));\n" +
                "            return num.contentEquals(ans2.reverse());\n" +
                "        }\n" +
                "\n" +
                "        static int Substring(String num,int count){\n" +
                "            int start=0;\n" +
                "            if(start==num.length()-1){\n" +
                "                return count;\n" +
                "            }\n" +
                "            if(Palindrome(num)){\n" +
                "                count++;\n" +
                "            }\n" +
                "            int length=num.length()-1;\n" +
                "            num=num.substring(0,length);\n" +
                "            return Substring(num.substring(0,length),count);\n" +
                "\n" +
                "        }\n" +
                "\n" +
                "\n" +
                "\n" +
                "    }\n" +
                "\n" +
                "\n";
    }
}
