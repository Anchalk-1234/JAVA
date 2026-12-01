class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] T = new int[nums.length];//memoriration arr store length of lis  srt m 1
        Arrays.fill(T, 1);

    // Start main pointer
    for (int i = 1; i < nums.length; i++)

      // Start second pointer
      for (int j = 0; j < i; j++)
        if (nums[i] > nums[j])//length of lis at i is atlest 1 greter in lis at j
          if (T[j] + 1 > T[i])
            T[i] = T[j] + 1;//we update aas jo b j m value h + 1 

    // find the max value
    int maxIndex = 0;
    for (int i = 0; i < T.length; i++)
      if (T[i] > T[maxIndex])
        maxIndex = i;

    return T[maxIndex]; 
    }
}