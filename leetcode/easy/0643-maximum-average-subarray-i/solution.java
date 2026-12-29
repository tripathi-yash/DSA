class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        double maxi = -Double.MAX_VALUE;
        double currSum = 0.0;

        for(int i=0; i<k; i++){
            currSum += nums[i]; 
        }

        double currAvg = currSum / k;
        maxi = Math.max(maxi, currAvg);

        for(int j=k; j<nums.length; j++){
            currSum += nums[j] - nums[j-k];
            currAvg = currSum / k;
            maxi = Math.max(maxi,currAvg);
        }

        return maxi;
    }
}