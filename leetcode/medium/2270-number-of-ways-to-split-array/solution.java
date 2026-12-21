class Solution {
    public int waysToSplitArray(int[] nums) {
        
        long totalSum = 0L, leftSum = 0L; 
        int n=nums.length;

        for(int i=0; i<n; i++){
            totalSum += nums[i];
        }

        int valid = 0;
        for(int j=0; j<n-1; j++){
            leftSum += nums[j];
            if(leftSum >= (totalSum - leftSum)) valid++;
        }

        return valid;
    }
}