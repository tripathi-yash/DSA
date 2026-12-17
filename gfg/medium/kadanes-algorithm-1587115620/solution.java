class Solution {
    int maxSubarraySum(int[] arr) {
        // Code here
        int currSum = 0, max = Integer.MIN_VALUE;
        
        for(int i=0; i<arr.length; i++){
            
            currSum += arr[i];
            max = Math.max(currSum, max);
            
            if(currSum < 0) currSum = 0;
            
        }
        
        return max;
    }
}
