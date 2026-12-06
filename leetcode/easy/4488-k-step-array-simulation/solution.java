class Solution {
    public int[] simulateArray(int[] nums, int k) {


        for(int i=0; i<k; i++){
            
            int[] updated = nums.clone();
            
            for(int j=0; j<nums.length; j++){

                if(j-1 >=0 && nums[j-1] < nums[j]) 
                    updated[j] += 1;
                
                if( j < nums.length-1 && nums[j+1] >= nums[j]) 
                    updated[j] -= 1;
            }
            nums = updated;
        }

        return nums;
    }
}