class Solution {
    public int majorityElement(int[] nums) {
        int c=1;
        int a=nums[0];
        Arrays.sort(nums);
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]){
            c++;
            if(c>(nums.length/2)) a=nums[i];
            }
            else c=1;
            }
                
    
        return a;
    }
}