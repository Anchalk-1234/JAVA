class Solution {
    public int wiggleMaxLength(int[] nums) {

       if (nums.length < 2)//less than 2 size 
            return nums.length;

        int prev = nums[1] - nums[0];//chek if prev diff is_ve or+ve
        int count = prev != 0 ? 2 : 1;//to store length; check 1 2 elmt diff if trye count 2 false h to 1 

        for (int i = 2; i < nums.length; i++) {
            int diff = nums[i] - nums[i - 1];//curr diff k leye

            if ((diff > 0 && prev <= 0) || (diff < 0 && prev >= 0)) {//if cur + and prev is-ve or curr is -ve and prev is ++
                count++;
                prev = diff;//diff is now prev
            }
        }
        return count;   
    }
}