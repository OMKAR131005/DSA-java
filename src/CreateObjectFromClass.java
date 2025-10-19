import java.lang.reflect.*;

public class CreateObjectFromClass {
    public static void main(String[] args) {
        try {
            // Load the compiled HelloWorld class
            Class<?> clazz = Class.forName("HelloWorld");

            // Create an instance (object) of the HelloWorld class
            Object helloWorldObject = clazz.getDeclaredConstructor().newInstance();

            System.out.println("Object of class HelloWorld created successfully: " + helloWorldObject);

        } catch (ClassNotFoundException e) {
            System.err.println("The HelloWorld class was not found. Ensure it's compiled and in the classpath.");
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}