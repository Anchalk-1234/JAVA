class Solution {

    int[][] t=new int [301][5001];//dp baynaya humne coins amount+1 
    int n;
    
    int solve(int i, int[] coins, int amount) {
       if(amount == 0)
            return t[i][amount] = 1;//humko required amount milgya
        
        if(i == n || amount < 0)//out of bound
            return 0;
        
         if(t[i][amount] != -1)//initaly dp -1 so jo b not retutn amount
            return t[i][amount];
        
        if(coins[i] > amount)
            return t[i][amount] = solve(i+1, coins, amount);//skip
        
        int take = solve(i, coins, amount-coins[i]);
        int skip = solve(i+1, coins, amount);
        
        return t[i][amount] = take+skip;
        
    }
    
     public int change(int amount, int[] coins) {
        n = coins.length;
       for (int[] row : t) {
            Arrays.fill(row, -1);//sert m -1
        }

        return solve(0, coins, amount);
    }
};
