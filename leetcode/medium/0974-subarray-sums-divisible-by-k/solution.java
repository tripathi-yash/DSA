class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        
        HashMap<Integer,Integer> map = new HashMap<>(k);

        map.put(0,1);
        int count = 0, prefixSum = 0, rem = 0;

        for(int i=0; i<nums.length; i++){
            prefixSum += nums[i];
            rem = ((prefixSum % k)+k)%k;
            count += map.getOrDefault(rem, 0);
            map.put(rem, map.getOrDefault(rem, 0)+1);
        }

        return count;
    }
}