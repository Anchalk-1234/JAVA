class Solution {
   int[][] t = new int[1001][1001];//store ;length of longest palindromic subsequence

    public int LPS(String s, int i, int j) {
        if (i > j)//no char left
            return 0;
        if (i == j)//when both pointer same idx only 1 cha ris left
            return 1;

        if (t[i][j] != -1)//initilally -1 jo nhi hogi usko return ans
            return t[i][j];
        if (s.charAt(i) == s.charAt(j))
            return t[i][j] = 2 + LPS(s, i + 1, j - 1);//inclue in pplaindrome
        else
            return t[i][j] = Math.max(LPS(s, i + 1, j), LPS(s, i, j - 1));//not match so max length wala stor
    }

    public int longestPalindromeSubseq(String s) {
        int m = s.length();
        for (int[] row : t) {
            Arrays.fill(row, -1);//-1 seh fill
        }
        return LPS(s, 0, m - 1); 
    }
}