class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        
        int[] map = new int[26];

        for(int i=0; i<magazine.length(); i++)   map[magazine.charAt(i) - 'a']++;    

        for(int j=0; j<ransomNote.length(); j++){
            if(map[ransomNote.charAt(j)-'a'] == 0) return false;
            else map[ransomNote.charAt(j)-'a']--;
        } 

        return true;
    }
}