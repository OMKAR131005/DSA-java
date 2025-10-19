public class kalayan {
    public static void main(String[] args) {
        displayPattern1(3);
    }

    public static void displayPattern1(int size) {
        // Upper part
        for (int ln = 1; ln <= size; ln++) {
            for (int space = size - ln; space > 0; space--) {
                System.out.print("  "); // Two spaces for alignment
            }
            for (int symb = ln; symb > 0; symb--) {
                if (symb % 2 == 1) { // Check for odd numbers
                    System.out.print("+ ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println(); // Move to the next line after each row
        }

        // Lower part
        for (int ln = 1; ln <= size - 1; ln++) {
            for (int space = ln; space > 0; space--) {
                System.out.print("  "); // Two spaces for alignment
            }
            for (int symb = size - ln; symb > 0; symb--) {
                if (symb % 2 == 1) { // Check for odd numbers
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}