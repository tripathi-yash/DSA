class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int miniSizeWindow = Integer.MAX_VALUE;
        int right = 0,left = 0, currSum = 0;

        while(right < nums.length){

            currSum += nums[right];

            while(currSum >= target){

                miniSizeWindow = Math.min(miniSizeWindow, right-left+1);
                currSum -= nums[left++];
            } 

            right++;
        }
        
        return miniSizeWindow == Integer.MAX_VALUE ? 0 : miniSizeWindow;
    }
}