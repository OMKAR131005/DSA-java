import javax.tools.*;
import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DynamicCodeExecution {
    public static void main(String[] args) throws Exception {
        String mycodeOutput = ExtractingLoop.getfinalcode("""
                public class CodeLoop {
                      public static void main(String[] args) {
                          String xyz;
                          for(int i=0;i<=9;i++){
                              String name="omkara"+i;
                              xyz=new String("om");
                              for(int j=0;j<=9;j++){
                                  int count=i*j;
                                  String a=new String("omkar");
                                  String b=new String("hello java");
                  
                              }
                          }
                  
                      }
                  }
              """);

        System.out.println(executeDynamicCode(mycodeOutput,extractClassName(mycodeOutput)));


    }

    public static String executeDynamicCode(String code,String className) throws IOException {
        // Save the code to a file
        File sourceFile = new File(className+".java");
        try (FileWriter writer = new FileWriter(sourceFile)) {
            writer.write(code);
        }


        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        int compilationResult = compiler.run(null, null, null, sourceFile.getPath());
        if (compilationResult != 0) {
            return "Compilation failed.";
        }


        Process process = Runtime.getRuntime().exec("java"+" "+className);
        StringBuilder output = new StringBuilder();


        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                    output.append(line).append("\n");

            }
        }


        return output.toString();
    }
    public static String finalOutput(String code) throws IOException {
        String output="xyz";
        StringBuilder sb=new StringBuilder(executeDynamicCode(code,extractClassName(code)));
        Pattern pattern=Pattern.compile("MyCounter=\\d+");
        Matcher matcher=pattern.matcher(sb.toString());
        while (matcher.find()){
           output=matcher.group();
        }

        return  output;
    }

        public static String extractClassName(String code) {
            String classRegex = "\\bclass\\s+(\\w+)";
            Pattern pattern = Pattern.compile(classRegex);
            Matcher matcher = pattern.matcher(code);
            if (matcher.find()) {
                return matcher.group(1);
            }
         return "omkar";
        }

}
