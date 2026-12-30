import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int tc = 1; tc <= T; tc++) {
            int N = sc.nextInt();
            int K = sc.nextInt();

            boolean[] submitted = new boolean[N + 1];

            for (int i = 0; i < K; i++) {
                submitted[sc.nextInt()] = true;
            }

            System.out.print("#" + tc);

            for (int i = 1; i <= N; i++) {
                if (!submitted[i]) {
                    System.out.print(" " + i);
                }
            }

            System.out.println();
        }
        sc.close();
    }
}