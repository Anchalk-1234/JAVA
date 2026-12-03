class Solution {
    int[][] t;
    int maxDiff(int[] nums, int l, int r) {
        if (l > r)
            return 0;//sare elmt exust
        if (l == r)
            return nums[l];//ek h elmt bacgha h

        if (t[l][r] != -1)//ans if alredy calculated
            return t[l][r];

        int take_left  = nums[l] - maxDiff(nums, l+1, r);//pick left diff=our coin-opoonnt diff
        int take_right = nums[r] - maxDiff(nums, l, r-1);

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
        return maxDiff(nums, 0, n - 1) >= 0;//l r m seh max chose
    }
}
