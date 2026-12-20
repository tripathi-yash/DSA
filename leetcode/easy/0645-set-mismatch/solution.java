class Solution {
    public int[] findErrorNums(int[] nums) {
        
        int[] ans = new int[2];
        int n = nums.length, actualSum = 0, uniqueSum = 0; 
        int expectedSum = n * (n+1)/2;

        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<nums.length; i++){
            actualSum += nums[i];
            set.add(nums[i]);
        }

        for(int val : set) uniqueSum += val;

        ans[0] = actualSum - uniqueSum;
        ans[1] = expectedSum - uniqueSum;

        return ans;
    }
}