import java.util.*;
public class smallestslidingWindow {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String Str = input.next();
        boolean[] visited = new boolean[256];
        for (int i = 0; i < Str.length(); i++) {
            visited[Str.charAt(i)] = true;
        }
        int diff = 0;
        for (int i = 0; i < Str.length(); i++) {
            if (visited[Str.charAt(i)]) {
                diff++;
                visited[Str.charAt(i)] = false;
            }
        }
        int len = Str.length();
        int first = 0;
        int second = 0;
        int[] count = new int[256];

        while (first < Str.length()) {

            while (diff > 0 && first < Str.length()) {
                if (count[Str.charAt(first)] == 0) {
                    diff--;
                }
                count[Str.charAt(first)]++;
                first++;
            }

            len = Math.min(len, first - second);
            while (diff != 1) {
                len = Math.min(len, first - second);
                count[Str.charAt(second)]--;
                if (count[Str.charAt(second)] == 0) {
                    diff++;
                }
                second++;
            }
        }
        System.out.println(len);
    }
}