class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        
        HashSet<Integer> seen = new HashSet<>();
        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<nums.length; i++){
            if(seen.contains(nums[i])) ans.add(nums[i]);
            else seen.add(nums[i]);
        }

        return ans;
    }
}