class Solution {
    public int[] rearrangeArray(int[] nums) {
        int PositiveIdx = 0; int NegtiveIdx =1;
        int[] ans  = new int[nums.length];
        for(int i = 0; i<nums.length; i++){
            if(nums[i] < 0){
                ans[NegtiveIdx] = nums[i];
                NegtiveIdx+=2;
            }
            else{
                ans[PositiveIdx] = nums[i];
                PositiveIdx+=2;
            }
        }
        return ans;
    }
}