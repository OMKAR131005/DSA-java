import java.util.ArrayList;
public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> L1 = new ArrayList<>();//declaring arraylist

        // int[]array=new int[3];
        int i = 0;
        while (i < 10) {
            L1.add(i);//taking input for arraylist or adding elemnt to list
            i++;

        }
        i = 0;
        while (i < L1.size()) {
            System.out.println(L1.get(i));
            i++;
        }
        System.out.println(L1);
        L1.add(0, 8890);//inserting at any postion
        System.out.println(L1);
        L1.set(1, 2);// updating element in list

        System.out.println(L1.remove(Integer.valueOf(890)));
        L1.remove(Integer.valueOf(8890));//use to elemnt form arraylist
        L1.remove(8);//use remove index number element index 8th element will be remove
        boolean ans = L1.contains(7);
        System.out.println(ans);
        System.out.println(L1);// printing list
        // if we do not specify class <>in it then we can pass anything to list
        ArrayList m = new ArrayList<>();
        m.add(9);
        m.add(6);
        m.add("omkar");
        m.add(9);
        m.add(6.23);
        m.add(90.44+444);
        m.add(9);
        m.add(6);
        m.add(90);

        System.out.println(m);


    }
}
