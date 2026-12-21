class Solution {
    public int[] shortestToChar(String s, char c) {
        
        int lastIdx = -1, left = 0;
        int[] ans = new int[s.length()];

        for(int right=0; right<s.length(); right++){

            if(s.charAt(right) == c){
                while(left<=right){
                    if(lastIdx >=0){
                        ans[left] = Math.min(right-left,left-lastIdx);
                    }
                    else{
                        ans[left] = right-left;
                    }
                    left++;
                }
                lastIdx = right;
            }
        }

        while(left < s.length()){
            ans[left] = left-lastIdx;
            left++;
        }

        return ans;
    }
}