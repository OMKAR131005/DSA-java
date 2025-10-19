import java.util.ArrayList;
public class ArrayListQ {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>>temp=new ArrayList<ArrayList<Integer>>();
        ArrayList<Integer>check=new ArrayList<>();
        check.add(0,10);
        check.add(1,20);
        temp.add(new ArrayList<>(check));
//        temp.removeLast();
        check.clear();
        temp.add(check);
        System.out.println(temp);
    }
}
