import java.util.Arrays;
public class Calculator2_0 {
    public static void main(String[] args) {
        System.out.println(calcuate("22*33-33+445/22+76*77-779"));
    }

    public static int calcuate(String Expression) {

        char[] symbolArr=new char[15];
        Arrays.fill(symbolArr,'z');
        String[]arr=Expression.split("[+" +
                "" +
                "" +
                "-/*]");
        int count=0;
        for(int i=0;i< Expression.length();i++){
           if(Expression.charAt(i)=='+'||Expression.charAt(i)=='/'||Expression.charAt(i)=='*'||Expression.charAt(i)=='-'){
               symbolArr[count]=Expression.charAt(i);
               count++;
           }
        }
        int []numbers=new int[arr.length];

        for(int i=0;i<arr.length;i++){
            numbers[i]=Integer.parseInt(arr[i]);
        }


        for (int i = 0; i < symbolArr.length && symbolArr[i] != 'z'; i++) {
            if (symbolArr[i] == '*' || symbolArr[i] == '/') {
                numbers[i] = symbolArr[i] == '*'
                        ? numbers[i] * numbers[i + 1]
                        : numbers[i] / numbers[i + 1];


                for (int j = i + 1; j < numbers.length - 1; j++) {
                    numbers[j] = numbers[j + 1];
                }
                for (int j = i; j < symbolArr.length - 1; j++) {
                    symbolArr[j] = symbolArr[j + 1];
                }
                i--;
            }
        }
        int result = numbers[0];
        for (int i = 0; i < symbolArr.length && symbolArr[i] != 'z'; i++) {
            if (symbolArr[i] == '+') {
                result += numbers[i + 1];
            } else if (symbolArr[i] == '-') {
                result -= numbers[i + 1];
            }
        }
        return result;
    }
}
