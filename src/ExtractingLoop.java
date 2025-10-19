import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.io.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.*;
public class ExtractingLoop {
   static String internedString = """
                          internedString = s.intern();
                     if (previousInternedString == internedString) {

                     } else {
                        Mycounter++;
                    }
                previousInternedString = internedString;
           """ ;
    public static void main(String[] args) throws Exception {
        String mycodeOutput = ExtractingLoop.getfinalcode("""
                public class CodeLoop {
                      public static void main(String[] args) {
                          String xyz;
                         String abz=new String("java hello");
                         String abw="hello i am"; 
                          for(int i=0;i<=3;i++){
                              String name="omkara"+i;
                              xyz=new String("om");
                              for(int j=0;j<=2;j++){
                                  int count=i*j;
                                  System.out.println("omkar");
                                  String a=new String("omkar");
                                  String b=new String("hello java");
                  
                              }
                          }
                  
                      }
                  }
              """);
        System.out.println(finalOutput(executeDynamicCode(mycodeOutput,extractClassName(mycodeOutput))));
        System.out.println(countObjectInNormalCode(mycodeOutput));
    }

    public static ArrayList<String> getLoop(String str) {
        ArrayList<String> loops = new ArrayList<>();
        String forPattern = "for\\s*\\([^)]*\\)\\s*\\{(?:[^{}]*|\\{[^{}]*\\})*\\}";
        String whilePattern = "while\\s*\\([^)]*\\)\\s*\\{(?:[^{}]*|\\{[^{}]*\\})*\\}";
        String doWhilePattern = "do\\s*\\{(?:[^{}]*|\\{[^{}]*\\})*\\}\\s*while\\s*\\([^)]*\\);";
        Pattern combinedPattern = Pattern.compile(forPattern + "|" + whilePattern + "|" + doWhilePattern);
        Matcher matcher = combinedPattern.matcher(str);
        while (matcher.find()) {
            loops.add(matcher.group());
        }
        return loops;
    }

    public static ArrayList<String> getLoopContainingString(String str){
        ArrayList<String>LoopList=getLoop(str);
        Pattern pattern=Pattern.compile("(String\\s+\\w+\\s*=\\s*new\\s+String\\(\\s*\\\"[^\\\"]*\\\"\\s*\\)\\s*;)|(String\\s+\\w+\\s*=\\s*\\\"[^\\\"]*\\\"\\s*\\+\\s*\\w+;)|new\\s+String\\(\"[^\"]*\"\\)|(\\w+)\\s*=\\s*\"([^\"]*)\"\\s*\\+\\s*(\\w+);");
        ArrayList<String>StringLoop=new ArrayList<>();
        for(int i=0;i<LoopList.size();i++){
            Matcher matcher=pattern.matcher(LoopList.get(i));
            while(matcher.find()){
                if(!StringLoop.contains(LoopList.get(i))) {
                    StringLoop.add(LoopList.get(i));
                }
            }
        }
        return StringLoop;
    }
    public static ArrayList<String> getModefiedLoops(String str) {
        ArrayList<String> loopWithString = getLoopContainingString(str);
        ArrayList<String> loopmodified = new ArrayList<>(loopWithString );
        for (int i = 0; i < loopWithString.size(); i++) {
            StringBuilder Str = new StringBuilder(loopWithString.get(i));
            Pattern pattern = Pattern.compile("(new\\s+String\\(\"[^\"]*\"\\))|(String\\s+\\w+\\s*=\\s*new\\s+String\\(\\s*\\\"[^\\\"]*\\\"\\s*\\)\\s*;)");
            Matcher matcher = pattern.matcher(Str);
            while (matcher.find()) {

                int index = matcher.end();
                Str.insert(index + 1, "Mycounter++;");
                loopWithString.set(i,Str.toString());

            }
            loopmodified.set(i,Str.toString());
        }
        return loopmodified;
    }
    public static ArrayList<String>FullyModifiedLoop(String Str){
        ArrayList<String>partiallyModified=getModefiedLoops(Str);
        ArrayList<String>internCode=ModifiyingInternString(Str);
        String pattern1 = "String\\s+\\w+\\s*=\\s*\\\"[^\\\"]*\\\"\\s*\\+\\s*\\w+;";
        String pattern2 ="(\\w+)\\s*=\\s*\"([^\"]*)\"\\s*\\+\\s*(\\w+);";
        Pattern pattern=Pattern.compile(pattern1+"|"+pattern2);
           ArrayList<String>fullModifiedLoopList=new ArrayList<>(partiallyModified);
           for(int i=0;i<partiallyModified.size();i++){
               Matcher matcher = pattern.matcher(partiallyModified.get(i));
               int count=0;
               String a=null;
               StringBuilder sb=new StringBuilder(partiallyModified.get(i));
               while(matcher.find()){
                   int index=partiallyModified.get(i).indexOf(matcher.group())+(matcher.group().length()+1);
                   sb.insert(index,internCode.get(count));
                   partiallyModified.set(i,sb.toString());
                   count++;
               }

               fullModifiedLoopList.set(i,sb.toString());

           }
           return fullModifiedLoopList;
    }

    public static ArrayList<String> getLoopContainingConcatwithVarible(String Str){
        ArrayList<String>loopWithStringObjects=getLoopContainingString(Str);
        ArrayList<String>loopWithStringConcat=new ArrayList<>();
        Pattern pattern =Pattern.compile("(String\\s+\\w+\\s*=\\s*\\\"[^\\\"]*\\\"\\s*\\+\\s*\\w+;)|(\\w+)\\s*=\\s*\"([^\"]*)\"\\s*\\+\\s*(\\w+);");
        for(int i=0;i<loopWithStringObjects.size();i++) {
            Matcher matcher = pattern.matcher(loopWithStringObjects.get(i));
            if(matcher.find()){
                loopWithStringConcat.add(loopWithStringObjects.get(i));
            }
        }
        return loopWithStringConcat;
    }
    public static ArrayList<String>getVaribleName(String code){
        ArrayList<String>loopWithStringconcate=getLoopContainingConcatwithVarible(code);
        ArrayList<String>VaribleNameList=new ArrayList<>();
        Pattern pattern =Pattern.compile("(String\\s+\\w+\\s*=\\s*\\\"[^\\\"]*\\\"\\s*\\+\\s*\\w+;)|(\\w+)\\s*=\\s*\"([^\"]*)\"\\s*\\+\\s*(\\w+);");
        for(int i=0; i<loopWithStringconcate.size();i++){
            Matcher matcher=pattern.matcher(loopWithStringconcate.get(i));
            while(matcher.find()){
                String myString=matcher.group();
                if(myString.startsWith("String")){
                    int index= myString.indexOf("String")+"String".length();
                    int indexOfEquals=myString.indexOf("=");
                    String varibleName=myString.substring(index,indexOfEquals);
                    VaribleNameList.add(varibleName);
                }
                else{
                    int index= 0;
                    int indexOfEquals=myString.indexOf("=");
                    String varibleName=myString.substring(index,indexOfEquals);
                    VaribleNameList.add(varibleName);
                }
            }
        }
        return VaribleNameList;
    }

    public static ArrayList<String> ModifiyingInternString(String code) {
        ArrayList<String> modifiedinternStrings = new ArrayList<>();
        ArrayList<String> varibleNameList = getVaribleName(code);
        for (int i = 0; i < varibleNameList.size(); i++) {
            String internStringCopy = internedString.replace("s.intern()", varibleNameList.get(i) + ".intern()");
            StringBuilder sb = new StringBuilder(internStringCopy);
            modifiedinternStrings.add(sb.toString());
        }

        return modifiedinternStrings;
    }
    public static String getModifiedCode(String str){
        ArrayList<String>loop=getLoopContainingString(str);
        ArrayList<String>loopmodified=FullyModifiedLoop(str);
        int index= str.indexOf("{");
        StringBuilder sb=new StringBuilder(str);
        sb.insert(index+1,"\n\t\tstatic int Mycounter=0;" +
                "\n\t\tstatic String previousInternedString = null;" +
                "\n\t\tstatic String internedString=null;");
        str=sb+"";
        for(int i=0; i<loop.size();i++){
            index=str.indexOf(loop.get(i));
            str= str.replace(loop.get(i),loopmodified.get(i));
        }
        return str;
    }
    public  static String getfinalcode(String str){
        String modifiedCode=getModifiedCode(str);
        int index=modifiedCode.lastIndexOf("}");
        modifiedCode=modifiedCode.substring(0,index);
        index=modifiedCode.lastIndexOf("}");
        modifiedCode=modifiedCode.substring(0,index);
        String printStatment="System.out.println(\"Mycounter=\"+Mycounter);";
        StringBuilder sb=new StringBuilder(modifiedCode);
        sb.append(printStatment);
        sb.append("\n\n\t\t}\n\n}");
        return sb.toString();
    }



    // execution part code
    public static String executeDynamicCode(String code,String className) throws IOException {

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
    public static String finalOutput(String output) throws IOException {
      Pattern pattern=Pattern.compile("Mycounter=\\d+");
      Matcher matcher=pattern.matcher(output);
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
    // handling the normal cases

    public static int countNormalObject(String Str){
        ArrayList<String>loopwithString=getLoopContainingString(Str);
        int count=0;
        for(int i=0;i<loopwithString.size();i++){
          count=count+countStringPool(loopwithString.get(i));
        }
        return count;
    }
    public static String removingAllLoops(String Str){
        ArrayList<String>loopwithString=getLoopContainingString(Str);
        for(int i=0;i<loopwithString.size();i++){
          Str=Str.replace(loopwithString.get(i),"xyz");
        }
        return Str;
    }
    public static int countObjectInNormalCode(String Str){
        int count=countNormalObject(Str);
        Str=removingAllLoops(Str);
        return countStringPool(Str)+countHeapObject(Str)+count;
    }

// for normal counting

    public static int countStringPool(String str) {
        int count = 0;
        Set<String> mySet = new HashSet<>();
        Pattern pattern = Pattern.compile("String\\s+([a-zA-Z_][a-zA-Z0-9_]*)\\s*=\\s*\"([^\"]*)\";|(\\s+([a-zA-Z_][a-zA-Z0-9_]*)\\s*=\\s*\"([^\"]*)\";)");
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            String fullMatch = matcher.group();

            int index = fullMatch.indexOf("=");
            String subString = fullMatch.substring(index + 1).trim();
            mySet.add(subString);
        }
        count = mySet.size();
        return count;
    }


    public static int countHeapObject(String str) {
        Pattern pattern = Pattern.compile("String\\s+\\w+\\s*=new\\s+String\\(\\s*\"([^\"]*)\"\\s*\\)|(new\\s+String\\(\"[^\"]*\"\\))");
        Matcher matcher = pattern.matcher(str);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

}



