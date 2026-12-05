class Solution {
    int[] dp= new int[101];
    public int rob(int[] nums) {
        int n=nums.length;
        dp[0]=0;
        dp[1]=nums[0];
        for(int i=2;i<=n;i++){
            int take=nums[i-1] + dp[i-2];
            int not_take=dp[i-1];
            dp[i]=Math.max(take,not_take);

        }return dp[n];
    }
    // public int solve(int i, int[] nums){
    //     if(i>nums.length-1) return 0;
    //     if(dp[i]!=-1) return dp[i];
    //     int take=nums[i]+ solve(i+2,nums);
    //     int not_take=solve(i+1,nums);
    //     return dp[i]=(Math.max(take,not_take));
    

    // }
}