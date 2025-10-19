  public class CodeLoop11 {
              static int Mycounter=0;static String previousInternedString = null;
              public static void main(String[] args) {
                  int count=0;

                  String a;
                  while(count<100){
                     String s="omkar"+count;
                      String internedString = s.intern();
                      if (previousInternedString == internedString) {

                      } else {
                          Mycounter++;
                      }
                      previousInternedString = internedString;
                      count++;
                  }

                  for(int i=0;i<100;i++){
                      if(i%3==0){
                          String s=new String("omkar");Mycounter++;
                      }
                      String s=new String("hi");
                  }

                  count=0;
                  while(count<100){
                      a="oo";
                      count++;
                  }

                  while(count<100){
                      String s="omkar"+count;
                      String internedString = s.intern();
                      if (previousInternedString == internedString) {

                      } else {
                          Mycounter++;
                      }
                      previousInternedString = internedString;
                      String sq="pm";
                      count++;
                  }

                  while(count<100){
                      String s="omkar";
                      String sq="pm";
                      count++;
                  }

                  for(int i=0;i<100;i++){
                      a=new String("gi");Mycounter++;
                      System.out.println("xuz");
                  }
                  for(int i=0;i<100;i++){
                      a="ss";
                      System.out.println("xuz");
                  }

              }
          }
