class Solution {
    public int candy(int[] ratings) {
        
        int n = ratings.length;
        int[] leftArr = new int[n];
        leftArr[0] = 1;

        for(int i=1; i<n; i++){
            if (ratings[i] > ratings[i-1]) leftArr[i] = leftArr[i-1] + 1;
            else leftArr[i] = 1;
        }

        int rightSum = 1, sum = leftArr[n-1];
        
        for(int j=n-2; j>=0; j--){
            if(ratings[j] > ratings[j+1]) rightSum += 1;
            else rightSum = 1;

            sum += Math.max(leftArr[j], rightSum);
        }

        return sum;
    }
}