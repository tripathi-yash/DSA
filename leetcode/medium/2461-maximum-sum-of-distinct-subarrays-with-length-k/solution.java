class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

       long maxi = Long.MIN_VALUE;
       long sum = 0;
       int n = nums.length;

       HashMap<Integer, Integer> map = new HashMap<>();

       for(int i=0; i<k; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
            sum += nums[i];
       } 
       
       if(map.size() == k) maxi = Math.max(maxi, sum);
       else maxi = 0;

       for(int j=k; j<n; j++){
            
            map.put(nums[j], map.getOrDefault(nums[j],0)+1);
            
            if(map.get(nums[j-k]) > 1) {
                map.put(nums[j-k], map.get(nums[j-k])-1); 
            }
            else map.remove(nums[j-k]);

            sum += nums[j] - nums[j-k];
            
            if(map.size() == k) maxi = Math.max(maxi, sum);
       }

       return maxi;
    }
}