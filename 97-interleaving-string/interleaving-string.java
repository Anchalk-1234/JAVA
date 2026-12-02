class Solution {

    Boolean[][] dp;

    boolean helper(String s1, String s2, String s3, int i, int j) {
        int k = i + j;
        if (i == s1.length() && j == s2.length()) {//if s1 s2 lasr m pahuch gya
            return true;
        }
        if (dp[i][j] != null) {//jab dp khli n ho as value h 
            return dp[i][j];
        }
        boolean x = false;
        boolean y = false;

        if (i < s1.length() && s1.charAt(i) == s3.charAt(k)) {
            x = helper(s1, s2, s3, i + 1, j);
        }

        if (j < s2.length() && s2.charAt(j) == s3.charAt(k)) {
            y = helper(s1, s2, s3, i, j + 1);
        }
        return dp[i][j] = x || y;//if any of trur return true
    }

    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length();
        int n = s2.length();

        if (m + n != s3.length()) {
            return false;
        }
        dp = new Boolean[m + 1][n + 1];//bollean 2d arr we need extra r col for emty string
        
        return helper(s1, s2, s3, 0, 0);
    }
}