class Solution {
    int[] dp= new int[46];
    
    public int climbStairs(int n) {
        Arrays.fill(dp,-1);
        return solve(n);
    }
    public int solve(int n){
        if(n<=1) return 1;
        if(dp[n]!=-1) return dp[n];
        int l=solve(n-1);
        int r=solve(n-2);
       return  dp[n]=l+r;
    }
}