class Solution {
    public int findLength(int[] nums1, int[] nums2) {
    int[][] dp = new int[nums1.length + 1][nums2.length + 1];//zize depend on input of 2 int arr (+1 for emty prefix 0)

    int max = 0;//yeh store hoga max subarr jo mila

    // Iterate over each position in the matrix
    for (int i = 1; i <= nums1.length; i++)
      for (int j = 1; j <= nums2.length; j++)

        // If numbers are equal
        if (nums1[i - 1] == nums2[j - 1]) {
          dp[i][j] = dp[i - 1][j - 1] + 1;//copy from top left and add 1

          max = Math.max(dp[i][j], max);//pure mat m serch kiya max find
        } else{
                    dp[i][j] = 0;//as yeh 2d arr hai to d[i][j] srts at 0 so we dont need else
         }

    return max;
    }
}