class Solution {
    public int majorityElement(int[] nums) {
        int c=0;
        int el=nums[0];
        for(int n:nums){
            if(c==0) {
                el=n;
               
            }
            c+=(n==el)? 1:-1;

        }return el;
    }
}