class Solution {
    public int minDeletion(String s, int k) {
        
        int[] distinct = new int[26];
        int count = 0;

        for(int i=0; i<s.length(); i++){
            int idx = s.charAt(i)-'a';
            if(distinct[idx] == 0) count++;
            distinct[idx]++;
        }
        
        if(count-k <= 0) return 0;
        
        int ans = 0;
        Arrays.sort(distinct);
        int toRemove = count - k;

        for(int val: distinct){
            
            if(val != 0) {
                ans += val;
                --toRemove;
            }

            if(toRemove == 0) break; 
        }

        return  ans;
    }
}