class Solution {
    public int[] sortedSquares(int[] nums) {

        int start = 0, end = nums.length-1,idx=nums.length-1;
        int[] arr = new int[nums.length];
        
        while(start <= end){

            int st = nums[start], en = nums[end]; 

            if( st*st > en*en ){
                arr[idx] = st*st;
                start++;
            }
            else{
                arr[idx] = en*en;
                end--;
            }

            idx--;
        }

        return arr;
    }
}