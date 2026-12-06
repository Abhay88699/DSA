class Solution {
    int dp[]=new int[101];
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        Arrays.fill(dp,-1);
        int first= solve(nums,0,nums.length-2);
        Arrays.fill(dp,-1);
        int second= solve(nums,1,nums.length-1);
        return Math.max(first,second);
    }
    public int solve(int[]nums, int i, int n){
        if(i>n)  return 0;
        if(dp[i]!=-1) return dp[i];
        int take=nums[i] + solve(nums,i+2,n);
        int not= 0+ solve(nums,i+1,n);
        return dp[i]=Math.max(take,not);
    }
}