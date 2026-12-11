class Solution {
    public int longestUniqueSubstr(String s) {
        // code here
        int maxi = 1, left = 0;
        boolean[] visited = new boolean[26];
        char[] ch = s.toCharArray();
        
        for(int right=0; right<ch.length; right++){
            
            while(visited[ch[right] - 'a']) {
                visited[ch[left] - 'a'] = false;
                left++;
            }
            
            visited[ch[right] - 'a'] = true;
            maxi = Math.max(maxi, right-left+1);
        }
        
        return maxi;
    }
}