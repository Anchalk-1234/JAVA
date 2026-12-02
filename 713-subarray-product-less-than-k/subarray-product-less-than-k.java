class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1)//ager k o hogya
            return 0;
        
        int n = nums.length;
        int count = 0;//result dtore
        
        int i = 0;
        int j = 0;
        int prod = 1;//product ider hoga varible h
        
        while (j < n) {
            prod *= nums[j];
            
            while (prod >= k) {
                prod /= nums[i];//product badha hogy ato devide kro i seh jab tak chota hoty ah
                i++;
            }
            
            count += (j - i) + 1;//j-i+1 seh no of subarr ending at j
            j++;
        }
        
        return count;
    }
}