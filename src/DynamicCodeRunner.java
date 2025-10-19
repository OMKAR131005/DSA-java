import javax.tools.*;
import java.io.*;
import java.lang.reflect.*;
import java.net.*;

public class DynamicCodeRunner {

    public static Object compileRunAndFetchField(String className, String code, String fieldName) throws Exception {
        // Write source code to a file
        File javaFile = new File(className + ".java");
        try (FileWriter writer = new FileWriter(javaFile)) {
            writer.write(code);
        }

        // Compile the file
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            throw new IllegalStateException("Java compiler not found. Are you using a JRE instead of a JDK?");
        }
        int compileResult = compiler.run(null, null, null, javaFile.getPath());
        if (compileResult != 0) {
            throw new RuntimeException("Compilation failed.");
        }

        // Load and run the class
        URLClassLoader classLoader = URLClassLoader.newInstance(new URL[] { new File("").toURI().toURL() });
        Class<?> cls = Class.forName(className, true, classLoader);

        // Call main method
        Method main = cls.getMethod("main", String[].class);
        main.invoke(null, (Object) new String[]{});

        // Access the static field
        Field field = cls.getDeclaredField(fieldName);
        field.setAccessible(true);
        return field.get(null); // Since it's static
    }

    public static void main(String[] args) {
        String generatedCode = """
            public class CodeLoop {
                static int Mycounter = 0;
                static String previousInternedString = null;
                static String internedString = null;

                public static void main(String[] args) {
                    int count = 0;
                    String b;
                    String d;
                    while (count < 100) {
                        String a = "omkar" + count;
                        internedString = a.intern();
                        if (previousInternedString == internedString) {
                        } else {
                            Mycounter++;
                        }
                        previousInternedString = internedString;

                        b = "omkara" + count;
                        internedString = b.intern();
                        if (previousInternedString == internedString) {
                        } else {
                            Mycounter++;
                        }
                        previousInternedString = internedString;

                        if (true) {
                            String f = new String("omkar2");
                            Mycounter++;
                        }

                        d = new String("omkar2");
                        Mycounter++;
                        count++;
                    }
                }
            }
        """;

        try {
            Object result = compileRunAndFetchField("CodeLoop", generatedCode, "Mycounter");
            System.out.println("Mycounter = " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
