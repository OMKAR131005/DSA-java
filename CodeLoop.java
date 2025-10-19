  public class CodeLoop {
		static int Mycounter=0;
		static String previousInternedString = null;
		static String internedString=null;
        public static void main(String[] args) {
            String xyz;
           String abz=new String("java hello");
           String abw="hello i am";
            for(int i=0;i<=3;i++){
                String name="omkara"+i;
               internedString =  name.intern();
          if (previousInternedString == internedString) {

          } else {
             Mycounter++;
         }
     previousInternedString = internedString;
                xyz=new String("om");Mycounter++;
                for(int j=0;j<=2;j++){
                    int count=i*j;
                    System.out.println("omkar");
                    String a=new String("omkar");
Mycounter++;                    String b=new String("hello java");
Mycounter++;
                }
            }

        System.out.println("Mycounter="+Mycounter);

		}

}