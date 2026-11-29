class Solution {
    public boolean makesquare(int[] matchsticks) {
        int sum = 0;
        for (int x : matchsticks) {//totl sum calculate
            sum += x;
        }
        if (sum % 4 != 0) {//divide by 4 f not possuble false
            return false;
        }
        int target = sum / 4;//haar side ka require sum
       
        Arrays.sort(matchsticks);//sort matchsticks
   
        if (matchsticks[matchsticks.length - 1] > target) {//larget stick not exeed target
            return false;
        }
        int[] sides = new int[4];
        return solve(matchsticks.length - 1, matchsticks, sides, target);
    }

    public boolean solve(int index, int[] arr, int[] sides, int target) {
        // All matchsticks are used
        if (index < 0) {
            return true;
        }
        int stick = arr[index];
        for (int i = 0; i < 4; i++) {//try 4 sides
            if (sides[i] + stick <= target) {//check curr add karne s exeed nhi hua target
                sides[i] += stick;
                if (solve(index - 1, arr, sides, target)) {
                    return true;
                }
                // Backtracking if sqyre nbhi bana
                sides[i] -= stick;
            }
            // Avoid if curr is emty dont try pslicing same stick in remaing emty sides
            if (sides[i] == 0) {
                break;
            }
        }
        return false;
    }
}
