class Solution {
    public int maxProduct(int[] nums) {
        
        int max1,max2;

        if(nums[0] > nums[1]) {
            max1=0;
            max2=1;
        }else{
            max1=1;
            max2=0;
        }

        for(int i=2; i<nums.length; i++){
            if(nums[i] > nums[max1]){
                max2 = max1;
                max1 = i;
            }
            else if(max1 != i && nums[i] > nums[max2] ){
                max2 = i;
            } 
        }

        return (nums[max1]-1) * (nums[max2]-1);
    }
}