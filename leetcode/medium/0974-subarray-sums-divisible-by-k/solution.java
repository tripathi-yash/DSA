class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        
        int[] map = new int[k];

        map[0]=1;
        int count = 0, prefixSum = 0, rem = 0;

        for(int i=0; i<nums.length; i++){
            prefixSum += nums[i];
            rem = ((prefixSum % k)+k)%k;
            count += map[rem];
            map[rem]++;
        }

        return count;
    }
}