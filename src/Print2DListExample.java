import java.util.ArrayList;

public class Print2DListExample {
    public static void main(String[] args) {
        // Create a 2D ArrayList
        ArrayList<ArrayList<Integer>> twoDList = new ArrayList<>();

        // Add rows to the 2D ArrayList
        for (int i = 0; i < 3; i++) {
            twoDList.add(new ArrayList<>());
        }

        // Add elements to the rows
        twoDList.get(0).add(1);
        twoDList.get(0).add(2);
        twoDList.get(1).add(3);
        twoDList.get(1).add(4);
        twoDList.get(2).add(5);
        twoDList.get(2).add(6);

        // Print the 2D ArrayList
        print2DList(twoDList);
    }

    public static void print2DList(ArrayList<ArrayList<Integer>> twoDList) {
        for (int i=0;twoDList.size()>i;i++) {
            for (int j=0; j<twoDList.get(i).size();j++ ){
                System.out.print(twoDList.get(i).get(j)+ " ");
            }
            System.out.println();
        }
    }
}
