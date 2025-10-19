package minProject;

import java.util.regex.*;

public class LoopRegexMatch {
    public static void main(String[] args) {
        // Sample code snippet
        String input = """
                
                       public class CodeLoop {
                         public static void main(String[] args) {
                             int count=0;
                             String b;
                             String d;
                             while(count<100){
                                 String a="omkar"+count;
                                 b="omkara"+count;
                                 if(true){
                                  String d=new String("omkar2");
                                 }
                                 String d=new String("0r2");
                                 count++;
                             }
         
                         }
                      
                """;

        // Compile the regex
        String pattern1 = "String\\s+\\w+\\s*=\\s*\\\"[^\\\"]*\\\"\\s*\\+\\s*\\w+;";
        String pattern2 ="(\\w+)\\s*=\\s*\"([^\"]*)\"\\s*\\+\\s*(\\w+);";
        Pattern pattern = Pattern.compile("(new\\s+String\\(\"[^\"]*\"\\))|String\\s+\\w+\\s*=\\s*new\\s+String\\(\\s*\\\"[^\\\"]*\\\"\\s*\\)\\s*;");
        Matcher matcher = pattern.matcher(input);


        // Find matches and print details
        while (matcher.find()) {
            System.out.println("index of"+matcher.group()+"is:"+matcher.end());

        }
    }
}
