class Solution {
    public int countSubarrays(int[] nums) {

        HashSet<Integer> seen = new HashSet<>();

        for(int val : nums) seen.add(val);
    
        return nums.length - seen.size();
    }
}