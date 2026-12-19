class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        
        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<nums.length; i++){
            while(nums[i] != nums[nums[i]-1]){
                int swapIdx = nums[i]-1;
                int temp = nums[i];
                nums[i] = nums[swapIdx];
                nums[swapIdx] = temp;
            }
        }

        for(int i=0; i<nums.length; i++){
            if(nums[i]!=i+1){
                ans.add(nums[i]);
            }
        }

        return ans;
    }
}