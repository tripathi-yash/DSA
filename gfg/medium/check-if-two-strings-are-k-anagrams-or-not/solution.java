class Solution {
    public boolean areKAnagrams(String s1, String s2, int k) {
        // code here
        int[] freqMap1 = new int[26];
        int[] freqMap2 = new int[26];
        
        
        if(s1.length() != s2.length()) return false;
        
        for(int i=0; i<s1.length(); i++){
            freqMap1[s1.charAt(i) - 'a']++;
            freqMap2[s2.charAt(i) - 'a']++;
            
        }
        
        int count = 0;
        
        for(int i=0; i<26; i++){
            
            if(freqMap1[i] > freqMap2[i])
            count += Math.abs(freqMap1[i] - freqMap2[i]) ;
            
            if(count > k) return false;
        }
        
        return true;
        
    }
}