class Solution {

    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public void sortColors(int[] nums) {
        
        int n = nums.length;
        int lo = 0, mid = 0, hi = n-1;

        while( mid <= hi){
            if(nums[mid] == 0){
                swap(nums,lo,mid);
                lo++; mid++;
            } else if(nums[mid] == 2){
                swap(nums,mid,hi);
                hi--;
            } else {
                mid++;
            }
        }
    }
}