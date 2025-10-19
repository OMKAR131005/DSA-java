package minProject;

public class StringInternCheck {
    static String previousInternedString = null;
    public static void main(String[] args) {
        int count = 0;
        String previousInternedString = null;

        while (count < 100) {

            String s = "omkar" + 1;

            String internedString = s.intern();


            if (previousInternedString == internedString) {
                System.out.println("Reusing pooled String for: " + s);
            } else {
                System.out.println("New String created and added to pool: " + s);
            }


            previousInternedString = internedString;

            count++;
        }
    }
}




