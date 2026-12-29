import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int tc = 1; tc <= T; tc++) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int count = 0;

            for (int i = 1; i * i <= B; i++) {
                int square = i * i;

                if (square >= A && isPalindrome(i) 
                        && isPalindrome(square)) {
                    count++;
                }
            }

            System.out.println("#" + tc + " " + count);
        }
    }

    static boolean isPalindrome(int n) {
        String str = String.valueOf(n);
        String reverse = new StringBuilder(str).reverse().toString();

        return str.equals(reverse);
    }
}