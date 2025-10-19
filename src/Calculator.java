import java.util.Arrays;

public class Calculator {
    public static void main(String[] args) {
        String number = "222+88*77";
        double result = calculateExpression(number);
        System.out.println("Final Answer: " + result);
    }
    public static double calculateExpression(String number) {
        boolean isAllPlusMinus = false;
        boolean isAllDivideMultiply = false;
        String[] numbers = number.split("\\s*([+\\-*/])\\s*");
        char[] operators = extractOperators(number);
        for (char operator : operators) {
            if (operator == 'Z') {
                continue;
            }
            if (operator == '+' || operator == '-') {
                isAllPlusMinus = true;
            }
            if (operator == '*' || operator == '/') {
                isAllDivideMultiply = true;
            }
        }


        return evaluate(numbers, operators, isAllPlusMinus, isAllDivideMultiply);
    }


    public static char[] extractOperators(String number) {
        char[] arr = new char[10];
        Arrays.fill(arr, 'Z'); // Default placeholder
        int count = 0;
        for (int i = 0; i < number.length(); i++) {
            char c = number.charAt(i);
            if (c == '+' || c == '-' || c == '/' || c == '*') {
                arr[count] = c;
                count++;
            }
        }
        return arr;
    }


    public static double evaluate(String[] numbers, char[] operators, boolean isAllPlusMinus, boolean isAllDivideMultiply) {
        int count = 0;
        double ans = 0;

        if (!isAllDivideMultiply && isAllPlusMinus) {
            for (int i = 0; i < numbers.length - 1; i++) {
                double a = Double.parseDouble(numbers[i]);
                double b = Double.parseDouble(numbers[i + 1]);
                if (operators[count] == '+' || operators[count] == '-') {
                    double c = calculate(a, b, operators[count]);
                    ans = c;
                    numbers[i + 1] = c + "";
                    count++;
                }
            }
        }

        if (isAllDivideMultiply && !isAllPlusMinus) {
            for (int i = 0; i < numbers.length - 1; i++) {
                double a = Double.parseDouble(numbers[i]);
                double b = Double.parseDouble(numbers[i + 1]);
                if (operators[count] == '/' || operators[count] == '*') {
                    double c = calculate(a, b, operators[count]);
                    ans = c;
                    numbers[i + 1] = c + "";
                    count++;
                }
            }
        }

        return ans;
    }


    public static double calculate(Double a, Double b, char operator) {
        return switch (operator) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> a / b;
            default -> 0;
        };
    }
}