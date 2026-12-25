import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int tc = 1; tc <= T; tc++) {
            int K = sc.nextInt();
            int N = 1 << K;

            int[] arr = new int[N];
            int sum = 0;

            for (int i = 0; i < N; i++) {
                arr[i] = sc.nextInt();
            }

            while (N > 1) {
                for (int i = 0; i < N; i += 2) {
                    sum += Math.abs(arr[i] - arr[i + 1]);
                    arr[i / 2] = Math.max(arr[i], arr[i + 1]);
                }

                N /= 2;
            }

            System.out.println("#" + tc + " " + sum);
        }
    }
}