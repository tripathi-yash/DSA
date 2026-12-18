class Solution {
    public int findMiddleIndex(int[] nums) {

        int total = 0;
        for(int i=0; i<nums.length; i++){
            total += nums[i];
        }

        int leftSum = 0;
        for(int j=0; j<nums.length; j++){
            
            if(leftSum == total-leftSum-nums[j]) return j;

            leftSum += nums[j];
        }
        
        return -1;
    }
}