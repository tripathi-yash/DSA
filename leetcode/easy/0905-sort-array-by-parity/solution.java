class Solution {
    public int[] sortArrayByParity(int[] nums) {
        
        int write = 0, n=nums.length;

        for(int read=0; read<n; read++){
            
            if((nums[read] & 1) == 0){
                int temp = nums[read];
                nums[read] = nums[write];
                nums[write] = temp;
                write++;
            }
        }

        return nums;
    }
}