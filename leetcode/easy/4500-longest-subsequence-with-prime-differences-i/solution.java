class Solution {

    public static boolean isPrime(int diff){
        if(diff <= 1) return false;

        boolean flag = true;

        for(int i=2; i*i<=diff; i++){
            if(diff % i == 0){
                flag = false;
                break;
            }

            if(!flag) return false;
        }

        return flag;
    }
    public int longestGoodSubsequence(int[] nums) {

        int maxi = 0, n = nums.length;
        if(n == 1) return 1;

        int[] dp = new int[n];
        Arrays.fill(dp,1);
        
        for(int i=0; i<n; i++){
            
            for(int j=0; j<i; j++){

                if(isPrime(i-j)){
                    dp[i] = Math.max(dp[i], dp[j]+1);
                }
            }

            maxi = Math.max(dp[i], maxi);
        }

        return maxi;
    }
}