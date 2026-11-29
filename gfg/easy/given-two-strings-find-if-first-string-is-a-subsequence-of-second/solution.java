class Solution {
    public boolean isSubSeq(String s1, String s2) {
        
        int idx = 0;
        int s1Len = s1.length();
        int s2Len = s2.length();
        
        for(int i=0; i<s2Len && idx < s1Len; i++){
             
            if(s1.charAt(idx) == s2.charAt(i)) idx++;
        }
        
        return idx == s1Len;
    }
};