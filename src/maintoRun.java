//public interface maintoRun {
//    public static void main(String[] args) {
//        System.out.println("omkar");
//    }
//    default void main2(){
//        System.out.println("omkaraa");
//    }
//    public static void main(String[] args) throws Exception {
//        String mycodeOutput = ExtractingLoop.getfinalcode("""
//                public class CodeLoop {
//                      public static void main(String[] args) {
//                          String xyz;
//                          String abc=new String("omkar");
//                          for(int i=0;i<=9;i++){
//                              String name="omkara"+i;
//                              xyz=new String("om");
//                              for(int j=0;j<=9;j++){
//                                  int count=i*j;
//                                  System.out.println("omkar");
//                                  String a=new String("omkar");
//                                  String b=new String("hello java");
//
//                              }
//                          }
//
//                      }
//                  }
//              """);
//        System.out.println(finalOutput(executeDynamicCode(mycodeOutput,extractClassName(mycodeOutput))));
//        System.out.println(countObjectInNormalCode(mycodeOutput));
//    }
//}
