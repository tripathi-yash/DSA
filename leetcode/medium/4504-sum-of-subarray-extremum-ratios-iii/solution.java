class Solution {
    public long extremumRatioSum(int[] nums) {
    
        long extremum = 0;
        int count = 1;
        
        for(int right=1; right<nums.length; right++){
            
            if(nums[right] == nums[right-1]) count++;
            else{
                extremum += (long) count * (count+1) / 2;
                count = 1;
            }
        }

        return extremum += (long) count * (count+1) / 2;
    }
}