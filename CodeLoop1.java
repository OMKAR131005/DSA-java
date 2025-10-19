      package minProject;
              public class CodeLoop1 {
                  static int Mycounter=0;
                  static String previousInternedString = null;
                  static String internedString=null;
                  public static void main(String[] args) {
                      int count = 0;
                      String b;
                      String d;
                      while (count < 100) {

                          String a = "omkar" + count;
                          internedString =  a .intern();
                          if (previousInternedString == internedString) {

                          } else {
                              Mycounter++;
                          }
                          previousInternedString = internedString;

                          b = "omkara" + count;
                          internedString = b .intern();
                          if (previousInternedString == internedString) {

                          } else {
                              Mycounter++;
                          }
                          previousInternedString = internedString;
                          if (true) {
                              String f = new String("omkar2");
                              Mycounter++;                  }
                          d = new String("omkar2");Mycounter++;
                          count++;
                      }

                  }
              }
