package minProject;

import java.util.regex.*;
import java.util.*;

public class Trial {

int count = 0;
    public Trial(String str) {
        this.count = countStringPool(str) + countHeapObject(str);
    }

    public static void main(String[] args) {

        String input = "public class trial2_2{\n" +
                "    String xy=\"om\";\n" +
                "    y=\"krishna\";\n" +
                "    String xyz=\"omkar\";\n" +
                "    String car=\"fortuner\";\n" +
                "    String car2=\"BmW\";\n" +
                "    String name=\"omkara\";\n" +
                "\n" +
                "    public static void main(String[] args) {\n" +
                "        String xyz1=new String(\"omkar\");\n" +
                "         ca1r=new String(\"fortuner\");\n" +
                "        String car12=new String(\"BmW\");\n" +
                "        String name1=new String(\"omkara\");\n" +
                "    }\n" +
                "\n" +
                "}";


        Trial t1 = new Trial(input);


        System.out.println("Total count: " + t1.count);
    }


    public int countStringPool(String str) {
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


    public int countHeapObject(String str) {
        Pattern pattern = Pattern.compile("String\\s+\\w+\\s*=new\\s+String\\(\\s*\"([^\"]*)\"\\s*\\)|(new\\s+String\\(\"[^\"]*\"\\))");
        Matcher matcher = pattern.matcher(str);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }
}