class Solution {
    int[][] t;
    int solve(int[] nums, int l, int r) {
        if (l > r)
            return 0;//sare elmt exust
        if (l == r)
            return nums[l];//ek h elmt bacgha h

        if (t[l][r] != -1)//ans if alredy calculated
            return t[l][r];

        int take_left = nums[l] + Math.min(solve(nums, l + 2, r),solve(nums, l + 1, r - 1));//opponent worst lega

        int take_right = nums[r] +Math.min(solve(nums, l, r - 2), solve(nums, l + 1, r - 1));

        return t[l][r] = Math.max(take_left, take_right);//best uthya
    }

    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        t = new int[n][n];

        for (int i = 0; i < n; i++) {//initialize -1
            Arrays.fill(t[i], -1);
        }
        int total = 0;
        for (int num : nums) {//ttl calculate
            total += num;
        }
        int player1 = solve(nums, 0, n - 1);
        int player2 = total - player1;

        return player1 >= player2;//it will return t ager1 jitha
    }
}
