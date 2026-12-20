class Solution {
    public int calculateScore(String word, String chars, int[] limits) {

        int[] freqMap = new int[26];

        for(int i=0; i<word.length(); i++){
            freqMap[(word.charAt(i) - 'a')]++;
        }
        
        int score = 0;
        for(int i=0; i<limits.length; i++){

            while(limits[i]-- > 0){
                if (freqMap[(chars.charAt(i) - 'a')]-- > 0){
                    score++;
                }
            }
        }

        return score;
    }
}