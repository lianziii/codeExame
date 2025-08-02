package daytwo;

public class longestPalindrome {
    public static void main(String[] args) {
        String s = "cbbd";
        String res = longestPalindromeSolution(s);
        System.out.println(res);
    }    

    public static String longestPalindromeSolution (String s) {
        int len = s.length();
        
        if (len <= 2) {
            return s;
        }

        boolean dp[][] = new boolean[len][len];
        int maxLen = 0;
        int start = 0;
        char[] ch = s.toCharArray();

        for (int i = 0; i < len; i++) {
            dp[i][i] = true;
        }

        for (int j = 1; j < len; j++) {
            for (int i = 1; i < j; i++) {
                if (ch[i] != ch[j]) {
                    dp[i][j] = false;
                } else {
                    if (j - i < 3) {
                        dp[i][j] = true;
                    } else {
                        dp[i][j] = dp[i + 1][j - 1];
                    }
                }

                if (dp[i][j] && j - i + 1 > maxLen) {
                    maxLen = j - i + 1;
                    start = i;
                }
            }
        }

        return s.substring(start, start + maxLen);

    }
}
