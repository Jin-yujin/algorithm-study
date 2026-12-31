import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int tc = 1; tc <= T; tc++) {
            int N = sc.nextInt();
            int M = sc.nextInt();

            int max = -1;
            int winner = 0;

            for (int i = 0; i < N; i++) {
                int sum = 0;

                for (int j = 0; j < M; j++) {
                    sum += sc.nextInt();
                }

                if (sum > max) {
                    max = sum;
                    winner = 1;
                } else if (sum == max) {
                    winner++;
                }
            }

            System.out.println("#" + tc + " " + winner + " " + max);
        }

        sc.close();
    }
}