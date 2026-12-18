class Solution {
    public int dominantIndex(int[] nums) {
        
        int maxi,maxi2;

        if(nums[0] > nums[1]) {
            maxi=0;
            maxi2 =1;
        }else{
            maxi = 1;
            maxi2 = 0;
        }

        for(int i=2; i<nums.length; i++){
            if(nums[maxi] < nums[i]) { 
                maxi2 = maxi;
                maxi = i;
                }
            else if(nums[maxi2] < nums[i] && maxi != maxi2 ) maxi2 = i;
        }

        if(nums[maxi]/2 < nums[maxi2]) return -1;

        return maxi;
    }
}