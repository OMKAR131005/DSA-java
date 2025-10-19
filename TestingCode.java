public class CodeLoop {
		static int Mycounter=0;
		static String previousInternedString = null;
		static String internedString=null;
      public static void main(String[] args) {
          String xyz;
          for(int i=0;i<99;i++){
              String name="omkara"+i;
               internedString =  name.intern();
          if (previousInternedString == internedString) {

          } else {
             Mycounter++;
         }
     previousInternedString = internedString;
              name="omakra"+1;
               internedString = name.intern();
          if (previousInternedString == internedString) {

          } else {
             Mycounter++;
         }
     previousInternedString = internedString;
              xyz=new String("om");Mycounter++;
              for(int j=0;j<66;j++){
                  int count=i*j;
                  String a=new String("omkar");
Mycounter++;                  String b=new String("hello java");
Mycounter++;                  
              }
          }

      }
  }