import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int tc = 1; tc <= T; tc++) {
            int N = sc.nextInt();
            int M = sc.nextInt();

            System.out.print("#" + tc);

            for (int i = Math.min(N, M) + 1;
                     i <= Math.max(N, M) + 1; i++) {
                System.out.print(" " + i);
            }

            System.out.println();
        }

        sc.close();
    }
}