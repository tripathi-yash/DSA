class Solution {

    public static int digSum(int dig){

        if (dig == 0) return 1;
        int sum = 0, rem = 0;

        while(dig !=0){
            rem = dig % 10;
            sum += rem;
            dig /= 10;
        }

        return sum;
    }

    public long countPairs(int[] nums, int d) {
        long count = 0;
        int n = nums.length, currSum = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int j=0; j<n; j++){

            int i = j - d;

            if(i >= 0){
                currSum = digSum(nums[i]);
                map.put(currSum, map.getOrDefault(currSum, 0) +1);
            }

            currSum = digSum(nums[j]);
            count += map.getOrDefault(currSum,0);
        }
        return count;
    }
}