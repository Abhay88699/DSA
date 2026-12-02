class Solution {
    public int majorityElement(int[] nums) {
        int c=0;
        int el=nums[0];
        for(int n:nums){
            if(c==0) {
                el=n;
                c=1;
            }
            else if(n==el) c++;
            else if(n!=el) c--;

        }return el;
    }
}