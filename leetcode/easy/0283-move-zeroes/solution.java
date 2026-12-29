class Solution {
    public void moveZeroes(int[] nums) {
        
        int read = 0, write = 0, n=nums.length;

        while(read<n){
            if(nums[read] != 0){
                int temp = nums[read];
                nums[read] = nums[write];
                nums[write] = temp;
                write++;
            }

            read++;
        }
    }
}