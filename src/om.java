import java.util.Scanner;

public class om {
    // Function to convert an integer to a byte using bitwise operations
    static int getByteI(int value) {
        // Mask the integer to retain only the lower 8 bits
        int maskedValue = value &(int )(Math.pow(2,15)-1);

        // Adjust for signed byte range (-128 to 127)
        if (maskedValue > 127) {
            maskedValue -= 256;
        }

        return maskedValue;
    }

    public static void main(String[] args) {
        System.out.println("Enter the number:");
        Scanner scanner = new Scanner(System.in);
        int inputValue = scanner.nextInt();
        int byteValue = getByteI(inputValue);
        System.out.println("Byte value: " + byteValue);
    }
}
