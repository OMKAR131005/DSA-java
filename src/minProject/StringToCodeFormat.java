package minProject;

import java.io.*;

public class StringToCodeFormat {
    public String runAndCleanFinalCode(String finalCode,String className) {
        try{
            File javaFile = new File(className+".java");
            //BufferedWriter writer = new BufferedWriter(new FileWriter(javaFile));
            FileWriter writer = new FileWriter(javaFile);
            writer.write(finalCode);
            writer.close();

            Process compile = Runtime.getRuntime().exec("javac "+javaFile.getName());
            compile.waitFor();

            Process run = Runtime.getRuntime().exec(className);
            BufferedReader reader = new BufferedReader(new InputStreamReader(run.getInputStream()));

            StringBuilder output = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            javaFile.delete();
            File classFile = new File(className+".class");
            classFile.delete();

            return output.toString();
        }catch(Exception e){
            return "Error: ";
        }
    }
}
