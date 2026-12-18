class Solution {
    public int dominantIndex(int[] nums) {
        
        int maxi = 0;

        for(int i=1; i<nums.length; i++){
            if(nums[maxi] < nums[i]) maxi = i;
        }

        for(int i=0; i<nums.length; i++){
            if(i != maxi && nums[maxi]/2 < nums[i]) return -1;
        }

        return maxi;
    }
}