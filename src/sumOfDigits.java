public class sumOfDigits {
    public static void main(String[] args) {
        sumOfDigits n=new sumOfDigits();
        System.out.println(n.sum0fDigit(1234));
    }
     StringBuilder sum0fDigit(int number){
         StringBuilder ans=sumOfDigi(number);
         ans.deleteCharAt(ans.length()-1);
        ans.append("=").append(sum(number));
        return  ans;
     }
     StringBuilder sumOfDigi(int number){
        StringBuilder ans=new StringBuilder();
        if(number==0){

             return ans;
        }
        return sumOfDigi(number/10).append(number%10).append("+");
    }
    int sum (int number){
        if(number==0){
            return 0;
        }
        return number%10+sum(number/10);
    }
}
