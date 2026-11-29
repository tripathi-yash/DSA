class Solution {
    public int findMirrorException(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }

        for(int j=0; j<nums.length; j++){
            
            String s = Integer.toString(nums[j]);
            String rev = new StringBuilder(s).reverse().toString();
            Integer n = Integer.parseInt(rev);
            
            if(!set.contains(n)) return nums[j];
        }

        return -1;
    }
}