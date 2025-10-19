import java.util.regex.*;
public class PatternAndMatcherLearning {
    public static void main(String[] args) {
        Pattern pattern=Pattern.compile("String\\s+\\w+\\s*=new\\s+String\\(\\s*\"([^\"]*)\"\\s*\\)");
        Matcher matcher= pattern.matcher("public class trial2_2{\n" +
                "    String xy=\"om\";\n" +
                "    String zy=\"om\";\n" +
                "    String xyz=\"omkar\";\n" +
                "    String car=\"fortuner\";\n" +
                "    String car2=\"BmW\";\n" +
                "    String name=\"omkara\";\n" +
                "\n" +
                "    public static void main(String[] args) {\n" +
                "        String xyz1=new String(\"omkar\");\n" +
                "        String ca1r=new String(\"fortuner\");\n" +
                "        String car12=new String(\"BmW\");\n" +
                "        String name1=new String(\"omkara\");\n" +
                "    }\n" +
                "\n" +
                "}");
        while(matcher.find()){
            System.out.println(matcher.group());
            String n=new String("somevavalue");
        }
    }
}
