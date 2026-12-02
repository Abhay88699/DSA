class Solution {
    public int maxSubArray(int[] nums) {
        int m=Integer.MIN_VALUE;
        int sum=0;
        for(int n:nums){
            sum+=n;
           
            if(sum>m) m=sum;
             if(sum<0) sum=0;
            
        }return m;
    }
}