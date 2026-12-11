class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        // code here
        int min = Integer.MAX_VALUE;
        int left = 0, sum = 0;
        
        for(int right=0; right < arr.length; right++){
            sum += arr[right];
            
            while(sum > x){
                min = Math.min(min, right-left+1);
                sum -= arr[left++];
            }
        }
        
        return min == Integer.MAX_VALUE ? 0 : min;
    }
}