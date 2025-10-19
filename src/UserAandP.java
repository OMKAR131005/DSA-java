import java.util.Scanner;

public class UserAandP {
    public static void main(String[] args) {
        String[] users = new String[100];
        String[] passwords = new String[100];
        Scanner input = new Scanner(System.in);
        // Registration
        System.out.println("Enter your username to sign up:");
        String name = input.nextLine();
        int index = getIndexForUsername(name);
        if (index == -1) {
            System.out.println("Invalid username.");
            return;
        }
        users[index] = name;
        System.out.println("Set the password (remember that space is not allowed in password):");
        String passkey = input.next();
        passwords[index] = passkey;

        System.out.println("Your registration is done.");
        input.nextLine(); // consume the leftover newline

        // Login
        System.out.println("If you want to log in, type 'true', else type 'false':");
        String choice = input.nextLine();

        if (choice.equalsIgnoreCase("true")) {
            System.out.println("Enter username and password:");
            String loginName = input.nextLine();
            String loginPass = input.nextLine();

            if (loginName.isEmpty() || loginPass.isEmpty()) {
                System.out.println("Username or password cannot be empty.");
                return;
            }

            index = getIndexForUsername(loginName);

            if (index != -1 && users[index] != null && users[index].equals(loginName) && passwords[index].equals(loginPass)) {
                System.out.println("Welcome to our service!");
            } else {
                System.out.println("Username and password did not match.");
            }
        } else {
            System.out.println("Thanks for registration.");
        }

        input.close();
    }

    private static int getIndexForUsername(String name) {
        if (name == null || name.isEmpty()) {
            return -1;
        }

        char firstChar = name.charAt(0);
        if (Character.isLowerCase(firstChar)) {
            return firstChar - 'a';
        } else if (Character.isUpperCase(firstChar)) {
            return firstChar - 'A';
        } else {
            return -1;
        }
    }
}
