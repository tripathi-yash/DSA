class Solution {
    public boolean find132pattern(int[] nums) {
        
        // input array has neg numbers; we want third > first(ith el) but < st.peek()(second)
        int third = Integer.MIN_VALUE; 

        int n = nums.length;
        Stack<Integer> stack = new Stack<>();

        for(int i=n-1; i>=0; i--){

            if(nums[i] < third){
                return true;
            }

            // pop until top is the greatest el(second) or empty
            while(!stack.isEmpty() && nums[i] > stack.peek()){ 
                third = stack.pop(); 
            }

            stack.push(nums[i]); // we will push the NGE
        }

        return false;
    }
}