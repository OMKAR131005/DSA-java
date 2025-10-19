public class string_builder {
    public static void main(String[] args) {
        char[]arr={'a'};
        StringBuilder str1=new StringBuilder();
        str1.append(" gawande").append("omka");
        System.out.println(str1);
        System.out.println(str1);
        str1.setCharAt(6,'G');
        System.out.println(str1);
        str1.deleteCharAt(6);
        System.out.println(str1);
        str1.insert(6,'g');
        System.out.println(str1);
        str1.reverse();
        System.out.println(str1);
        str1.delete(6,12);
       // str1.reverse();

        System.out.println(str1);


    }
}
