class Solution {

    public static long[][] sumS(int[] nums, int n){

        long[] prefix = new long[n], suffix = new long[n];
        prefix[0] = (long)nums[0];
        suffix[n-1] = (long)nums[n-1];

        for(int i=0; i<n-1; i++){
            prefix[i+1] = prefix[i] + nums[i+1];
        }

        for(int i=n-1; i>0; i--){
            suffix[i-1] = suffix[i] + nums[i-1]; 
        }

        return new long[][] {prefix,suffix};
    }

    public int minimumAverageDifference(int[] nums) {
        
        int n = nums.length, ans_idx = 0;
        long mini = Long.MAX_VALUE;
        long[][] sums = sumS(nums,n);

        for(int i=0; i<n; i++){
            int pre_idx = i, post_idx = i+1;

            long curr = (post_idx == n) ? Math.abs(sums[0][pre_idx]/n) : 
                Math.abs(sums[0][pre_idx]/post_idx - sums[1][post_idx]/(n-post_idx));
            
            if(curr < mini){
                mini = curr;
                ans_idx = i;
            }
        }

        return ans_idx;
    }
}