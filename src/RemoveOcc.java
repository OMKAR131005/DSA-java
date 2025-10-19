public class RemoveOcc {
    public static void main(String[] args) {
        String s="omkar";
        String part="om";

        while(true){
            if(s.indexOf(part)>=0){
                s=s.substring(0,s.indexOf(part))+s.substring(s.indexOf(part)+part.length());
            }
            else{
                break;
            }
        }
        System.out.println(s);
    }
}
