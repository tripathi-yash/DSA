class Solution {
    public char nonRepeatingChar(String s) {
        // code here
        int[] freqMap = new int[26];
        
        for(int i=0; i<s.length(); i++){
            freqMap[s.charAt(i) - 'a']++;
        }
        
        for(int j=0; j<s.length(); j++){
            if(freqMap[s.charAt(j) - 'a'] == 1) return s.charAt(j);
        }
        
        return '$';
    }
}
