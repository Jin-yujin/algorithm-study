import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int tc = 1; tc <= T; tc++) {
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;

            for (int i = 0; i < 10; i++) {
                int num = sc.nextInt();
                int sum = 0;

                while (num > 0) {
                    sum += num % 10;
                    num /= 10;
                }

                max = Math.max(max, sum);
                min = Math.min(min, sum);
            }

            System.out.println("#" + tc + " " + max + " " + min);
        }
        sc.close();
    }
}