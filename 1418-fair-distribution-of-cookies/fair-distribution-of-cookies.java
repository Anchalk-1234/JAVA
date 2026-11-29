class Solution {
    int result = Integer.MAX_VALUE;//as result ko min chye 

     public int distributeCookies(int[] cookies, int k) {
        int[] children = new int[k];//crate arr to store how many cookies each child can hav
        solve(0, cookies, children, k);//initiallyy 0
        return result;
    }

    public void solve(int idx, int[] cookies, int[] children, int k) {
        if (idx == cookies.length) {
            int ans = 0;//max cookie recived to child
            for (int x : children) {
                ans = Math.max(ans, x);
            }
            result = Math.min(result, ans);
            return;
        }
        int candy = cookies[idx];//seclt curr bag

        for (int i = 0; i < k; i++) {//try evy child
            children[i] += candy;//we goive curr bag to i child

            // Recursive call
            solve(idx + 1, cookies, children, k);

            // Backtrack
            children[i] -= candy;
        }
    }
}

