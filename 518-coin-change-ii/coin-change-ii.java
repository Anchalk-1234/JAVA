class Solution {
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];//store result
        dp[0] = 1;//only 1 way to make amount 0

        for (int coin : coins) {//pick coin
            for (int j = coin; j <= amount; j++) {//calculate ways
                dp[j] += dp[j - coin];
            }
        }

        return dp[amount];
    }
}