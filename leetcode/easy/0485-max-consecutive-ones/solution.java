class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        
        int maxi = 0, count = 0;
        
        for(int right=0; right<nums.length; right++){
            if(nums[right] == 0){
                count = 0;
            }
            else count++;
            
            maxi = Math.max(count, maxi);
        }

        return maxi;
    }
}