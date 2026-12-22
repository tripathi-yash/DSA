class Solution {
    public int minDeletion(String s, int k) {
        
        int[] distinct = new int[26];
        List<Integer> freqVal = new ArrayList<>();

        for(int i=0; i<s.length(); i++){
            distinct[s.charAt(i)-'a']++;
        }
        
        int ans = 0;
        for(int j=0; j<26; j++){
            if(distinct[j] != 0){
                freqVal.add(distinct[j]);
            }
        }

        if(freqVal.size()-k <= 0) return 0;
        Collections.sort(freqVal);
        
        int toRemove = freqVal.size() - k;
        for(int val: freqVal){
            ans += val;
            if(--toRemove == 0) break; 
        }

        return  ans;
    }
}