class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        
        HashMap<Integer,Integer> map = new HashMap<>();
        int left = 0, maxi = 1;

        for(int right = 0; right<nums.length; right++){
            
            map.put(nums[right], map.getOrDefault(nums[right],0)+1);
            
            while(map.containsKey(nums[right]) && map.get(nums[right]) > k){
                if(map.get(nums[left])>0) {
                    map.put(
                        nums[left], 
                        map.get(nums[left])-1
                        );
                }
                left++;
            }

            maxi = Math.max(maxi, right-left+1);
        }

        return maxi;
    }
}