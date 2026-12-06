class Solution {
    
    public void solve(char[] str, int idx,StringBuilder curr, List<String> ans){
        
        if(idx == str.length){
            ans.add(curr.toString());
            return;
        }
            
        curr.append(str[idx]);
        solve(str,idx+1,curr,ans);
        curr.deleteCharAt(curr.length()-1);
        solve(str,idx+1,curr,ans);
            
    }
    public List<String> powerSet(String s) {
        // Code here
        char[] str = s.toCharArray();
        
        List<String> ans = new ArrayList<>();
        
        solve(str, 0, new StringBuilder(), ans);
        
        Collections.sort(ans);
        
        return ans;
     }
}