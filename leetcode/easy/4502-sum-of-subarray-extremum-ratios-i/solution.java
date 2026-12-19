class Solution {
    public static int max(int[] arr, int i, int j){
        int max = Integer.MIN_VALUE;

        while(i<=j){
            if(arr[i] > max) max = arr[i];
            i++;
        }

        return max;
    }
    
    public static int min(int[] arr, int i, int j){
        int min = Integer.MAX_VALUE;

        while(i<=j){
            if(arr[i] < min) min = arr[i];
            i++;
        }

        return min;
    }
    
    public double extremumRatioSum(int[] nums) {

        double extremum = 0.0;

        for(int i=0; i<nums.length; i++){
            for(int j=i; j<nums.length; j++){
                int max = max(nums, i, j);
                int min = min(nums, i, j);

                extremum += (double)max/min;
            }
        }

        return extremum;
    }
}